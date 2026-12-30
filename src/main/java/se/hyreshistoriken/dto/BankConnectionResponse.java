package se.hyreshistoriken.dto;

import java.time.LocalDateTime;

public record BankConnectionResponse(
        String accountNumber,
        LocalDateTime connectedAt,
        int savedTransactions
) {
}