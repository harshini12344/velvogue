package com.ecommerce.backend.dto;

import lombok.Data;

@Data
public class PaymentIntentDto {
    private Long amount;
    private String currency;
    private String description;
}
