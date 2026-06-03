package com.example.demo.controller;

import com.example.demo.dto.ApplyPromotionRequest;
import com.example.demo.dto.PromotionRequest;
import com.example.demo.entity.Order;
import com.example.demo.entity.Promotion;
import com.example.demo.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<Promotion> createPromotion(
            @Valid @RequestBody PromotionRequest request) {

        return ResponseEntity.ok(
                promotionService.createPromotion(request)
        );
    }

    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromotion(
            @RequestBody ApplyPromotionRequest request) {

        return ResponseEntity.ok(
                promotionService.applyPromotion(request)
        );
    }
}

