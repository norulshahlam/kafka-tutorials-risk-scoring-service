package com.example.RiskScoringService.events;

import lombok.Builder;

@Builder
public record Transaction(
        Integer transactionId,
        String userId,
        double amount,
        String timestamp
) {
}