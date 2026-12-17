package se.hyreshistoriken.bank;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class SimulatedBank implements BankDataProvider {

    @Override
    public List<BankTransaction> getTransactions(String accountNumber) {
        return switch (accountNumber) {
            case "1111-1" -> linaTransactions();
            default -> List.of();
        };
    }

    private List<BankTransaction> linaTransactions() {
        List<BankTransaction> transactions = new ArrayList<>();
        LocalDate start = LocalDate.of(2026, 12, 1);

        for (int i = 0; i < 24; i++) {
            LocalDate month = start.minusMonths(i);

            transactions.add(new BankTransaction(
                    "LINA-RENT-" + i,
                    month.withDayOfMonth(27),
                    new BigDecimal("8500"),
                    BankTransaction.Direction.OUTGOING,
                    "Bostads AB Malmö",
                    "BG 5123-4567"
            ));

            transactions.add(new BankTransaction(
                    "LINA-SALARY-" + i,
                    month.withDayOfMonth(25),
                    new BigDecimal("28000"),
                    BankTransaction.Direction.INCOMING,
                    "Uppdragsgivare AB",
                    "1111-1"
            ));

            transactions.add(new BankTransaction(
                    "LINA-ICA-" + i,
                    month.withDayOfMonth(10),
                    new BigDecimal("2000"),
                    BankTransaction.Direction.OUTGOING,
                    "ICA Maxi Malmö",
                    "BG 5555-1234"
            ));

            transactions.add(new BankTransaction(
                    "LINA-SPOTIFY-" + i,
                    month.withDayOfMonth(1),
                    new BigDecimal("129"),
                    BankTransaction.Direction.OUTGOING,
                    "Spotify AB",
                    "BG 5050-1055"
            ));

            transactions.add(new BankTransaction(
                    "LINA-SWISH-" + i,
                    month.withDayOfMonth(26),
                    new BigDecimal("8400"),
                    BankTransaction.Direction.OUTGOING,
                    "Johan Svensson",
                    "Swish 0701234567"
            ));
        }
        return transactions;
    }
}
