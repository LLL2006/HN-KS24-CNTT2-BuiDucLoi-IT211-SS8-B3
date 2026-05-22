package com.re.ss8b3.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RefundRequest {

    @Pattern(
            regexp = "^[A-Z0-9]+$",
            message = "Transaction code không hợp lệ"
    )
    private String transactionCode;

    @Min(value = 1, message = "Amount phải lớn hơn 0")
    private Double amount;
}
