package com.re.ss8b3.controller;

import com.re.ss8b3.dto.ApiDataResponse;
import com.re.ss8b3.dto.PaymentRequest;
import com.re.ss8b3.dto.RefundRequest;
import com.re.ss8b3.entity.Transaction;
import com.re.ss8b3.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<ApiDataResponse<Transaction>> domestic(
            @Valid @RequestBody PaymentRequest request
    ) {

        Transaction transaction =
                paymentService.processDomesticPayment(
                        request.getAmount(),
                        request.getCurrency()
                );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán nội địa thành công",
                        transaction,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/international")
    public ResponseEntity<ApiDataResponse<Transaction>> international(
            @Valid @RequestBody PaymentRequest request
    ) {

        Transaction transaction =
                paymentService.processInternationalPayment(
                        request.getAmount(),
                        request.getCurrency()
                );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán quốc tế thành công",
                        transaction,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/refund")
    public ResponseEntity<ApiDataResponse<Transaction>> refund(
            @Valid @RequestBody RefundRequest request
    ) {

        Transaction transaction =
                paymentService.processRefund(
                        request.getTransactionCode(),
                        request.getAmount()
                );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Hoàn tiền thành công",
                        transaction,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<?>> handleValidation(
            MethodArgumentNotValidException e
    ) {

        String message = e.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        message,
                        null,
                        HttpStatus.BAD_REQUEST
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiDataResponse<?>> handleException(
            Exception e
    ) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        e.getMessage(),
                        null,
                        HttpStatus.BAD_REQUEST
                ),
                HttpStatus.BAD_REQUEST
        );
    }
}