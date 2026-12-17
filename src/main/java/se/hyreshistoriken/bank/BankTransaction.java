package se.hyreshistoriken.bank;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BankTransaction(
        String externalId,
        LocalDate date,
        BigDecimal amount,
        Direction direction,
        String recipientName,
        String recipientAccount
) {
    public enum Direction {
        INCOMING,
        OUTGOING
    }
}