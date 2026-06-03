package com.example.demo.handler;

import com.example.demo.dto.ErrorResponse;
import com.example.demo.exception.PromotionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(PromotionException.class)
    public ResponseEntity<ErrorResponse> handlePromotionException(
            PromotionException ex) {

        log.warn("Business Exception: {}", ex.getMessage());

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse.builder()
                                .status(400)
                                .errorCode("PROMO_INVALID")
                                .message(ex.getMessage())
                                .build()
                );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        log.warn("Validation Error: {}", message);

        return ResponseEntity
                .badRequest()
                .body(
                        ErrorResponse.builder()
                                .status(400)
                                .errorCode("PROMO_INVALID")
                                .message(message)
                                .build()
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception ex) {

        log.error("System Error: ", ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        ErrorResponse.builder()
                                .status(500)
                                .message("Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên")
                                .build()
                );
    }
}

