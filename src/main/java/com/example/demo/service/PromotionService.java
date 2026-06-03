package com.example.demo.service;

import com.example.demo.dto.ApplyPromotionRequest;
import com.example.demo.dto.PromotionRequest;
import com.example.demo.entity.Order;
import com.example.demo.entity.Promotion;
import com.example.demo.exception.PromotionException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public Promotion createPromotion(PromotionRequest request) {
        log.debug("Creating promotion with code: {}, discountPercent: {}", request.getCode(), request.getDiscountPercent());

        Promotion promotion = Promotion.builder()
                .code(request.getCode())
                .discountPercent(request.getDiscountPercent())
                .isActive(request.getIsActive())
                .build();

        Promotion savedPromotion = promotionRepository.save(promotion);
        log.info("Promotion created successfully with id: {}", savedPromotion.getId());
        return savedPromotion;
    }

    public Order applyPromotion(ApplyPromotionRequest request) {
        log.debug("Applying promotion with code: {} to order: {}", request.getPromoCode(), request.getOrderId());

        if ("EXPIRED".equals(request.getPromoCode())) {
            log.warn("Promotion with code 'EXPIRED' has been expired");
            throw new PromotionException("Mã giảm giá đã hết hạn");
        }

        if ("CRASH".equals(request.getPromoCode())) {
            log.warn("Attempting to apply crash test promotion code");
            throw new NullPointerException("Test hệ thống");
        }

        Promotion promotion = promotionRepository
                .findByCode(request.getPromoCode())
                .orElseThrow(() -> {
                    log.warn("Promotion with code '{}' not found", request.getPromoCode());
                    return new PromotionException("Mã giảm giá không tồn tại");
                });

        if (!promotion.getIsActive()) {
            log.warn("Promotion with code '{}' is inactive", request.getPromoCode());
            throw new PromotionException("Mã giảm giá đã bị vô hiệu hóa");
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> {
                    log.warn("Order with id {} not found", request.getOrderId());
                    return new PromotionException("Không tìm thấy đơn hàng");
                });

        double discount =
                order.getTotalAmount()
                        * promotion.getDiscountPercent()
                        / 100.0;

        order.setDiscountAmount(discount);
        order.setFinalAmount(order.getTotalAmount() - discount);

        Order updatedOrder = orderRepository.save(order);
        log.info("Promotion applied successfully. OrderId: {}, DiscountAmount: {}, FinalAmount: {}",
                 order.getId(), discount, order.getFinalAmount());
        return updatedOrder;
    }
}

