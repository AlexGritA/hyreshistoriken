package se.hyreshistoriken.bank;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Component
public class SimulatedBank implements BankDataProvider {

    @Override
    public List<BankTransaction> getTransactions(String accountNumber) {
        return switch (accountNumber) {
            case "1111-1" -> linaTransactions();
            case "2222-2" -> erikTransactions();
            case "3333-3" -> saraTransactions();
            case "4444-4" -> amirTransactions();
            default -> List.of();
        };
    }
    /**
     * Lina: the ideal tenant. Pays the same rent to the same landlord on time every month.
     * Also includes recurring non-rent transactions, including a monthly Swish of a similar
     * amount to a friend, to verify that rent detection relies on the recipient and not only the amount.
     */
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
    /**
     * Erik: an hourly worker with an irregular payment history.
     * Rent is paid late in some months and missing entirely in one month,
     * so the payment profile can show late payments and gaps, not only on-time ones.
     * His salary also varies, as it does for hourly employment.
     */
    private List<BankTransaction> erikTransactions() {
        List<BankTransaction> transactions = new ArrayList<>();
        LocalDate start = LocalDate.of(2026, 12, 1);

        Set<Integer> lateMonths = Set.of(3, 8, 15);
        int missingMonth = 11;

        for (int i = 0; i < 24; i++) {
            LocalDate month = start.minusMonths(i);

            if (i != missingMonth) {
                LocalDate rentDate = lateMonths.contains(i)
                        ? month.withDayOfMonth(27).plusDays(8)
                        : month.withDayOfMonth(27);

                transactions.add(new BankTransaction(
                        "ERIK-RENT-" + i,
                        rentDate,
                        new BigDecimal("7200"),
                        BankTransaction.Direction.OUTGOING,
                        "Malmö Hem AB",
                        "BG 5234-5678"
                ));
            }

            transactions.add(new BankTransaction(
                    "ERIK-SALARY-" + i,
                    month.withDayOfMonth(25),
                    new BigDecimal(18000 + (i % 3) * 2000),
                    BankTransaction.Direction.INCOMING,
                    "Bemanning Syd AB",
                    "2222-2"
            ));

            transactions.add(new BankTransaction(
                    "ERIK-ICA-" + i,
                    month.withDayOfMonth(12),
                    new BigDecimal("1500"),
                    BankTransaction.Direction.OUTGOING,
                    "ICA Kvantum Malmö",
                    "BG 5555-1234"
            ));
        }
        return transactions;
    }
    /**
     * Sara: a student who moves to a new landlord halfway through the period.
     * With her first landlord the rent is raised once, as happens with yearly rent increases.
     * After the move she pays a different amount to a different recipient, so rent detection
     * must handle both a changed amount and a changed landlord while still forming one history.
     */
    private List<BankTransaction> saraTransactions() {
        List<BankTransaction> transactions = new ArrayList<>();
        LocalDate start = LocalDate.of(2026, 12, 1);

        for (int i = 0; i < 24; i++) {
            LocalDate month = start.minusMonths(i);

            if (i >= 12) {
                BigDecimal oldRent = i >= 18 ? new BigDecimal("4200") : new BigDecimal("4350");

                transactions.add(new BankTransaction(
                        "SARA-RENT-" + i,
                        month.withDayOfMonth(27),
                        oldRent,
                        BankTransaction.Direction.OUTGOING,
                        "Studentbostäder Lund AB",
                        "BG 5345-6789"
                ));
            } else {
                transactions.add(new BankTransaction(
                        "SARA-RENT-" + i,
                        month.withDayOfMonth(27),
                        new BigDecimal("5100"),
                        BankTransaction.Direction.OUTGOING,
                        "Malmö Studentbo AB",
                        "BG 5456-7890"
                ));
            }

            transactions.add(new BankTransaction(
                    "SARA-CSN-" + i,
                    month.withDayOfMonth(25),
                    new BigDecimal("12000"),
                    BankTransaction.Direction.INCOMING,
                    "CSN",
                    "3333-3"
            ));

            transactions.add(new BankTransaction(
                    "SARA-ICA-" + i,
                    month.withDayOfMonth(15),
                    new BigDecimal("1200"),
                    BankTransaction.Direction.OUTGOING,
                    "ICA Nära Lund",
                    "BG 5555-1234"
            ));
        }
        return transactions;
    }
    /**
     * Amir: shares an apartment and pays the full rent once a month.
     * January rent is paid in advance in December, so December contains two rent payments
     * and January contains none. Rent detection must not treat this as a gap or a double payment.
     * He also receives a monthly Swish from his roommate, which is incoming and must be ignored.
     */
    private List<BankTransaction> amirTransactions() {
        List<BankTransaction> transactions = new ArrayList<>();
        LocalDate start = LocalDate.of(2026, 12, 1);

        for (int i = 0; i < 24; i++) {
            LocalDate month = start.minusMonths(i);
            boolean paidInAdvance = month.getMonthValue() == 1;

            LocalDate rentDate = paidInAdvance
                    ? month.minusMonths(1).withDayOfMonth(15)
                    : month.withDayOfMonth(27);

            transactions.add(new BankTransaction(
                    "AMIR-RENT-" + i,
                    rentDate,
                    new BigDecimal("9600"),
                    BankTransaction.Direction.OUTGOING,
                    "Hyresbolaget Syd AB",
                    "BG 5567-8901"
            ));

            transactions.add(new BankTransaction(
                    "AMIR-SALARY-" + i,
                    month.withDayOfMonth(25),
                    new BigDecimal("26000"),
                    BankTransaction.Direction.INCOMING,
                    "Malmö Stad",
                    "4444-4"
            ));

            transactions.add(new BankTransaction(
                    "AMIR-SWISH-" + i,
                    month.withDayOfMonth(24),
                    new BigDecimal("4800"),
                    BankTransaction.Direction.INCOMING,
                    "Omar Hassan",
                    "Swish 0709876543"
            ));

            transactions.add(new BankTransaction(
                    "AMIR-ICA-" + i,
                    month.withDayOfMonth(8),
                    new BigDecimal("1800"),
                    BankTransaction.Direction.OUTGOING,
                    "ICA Supermarket Malmö",
                    "BG 5555-1234"
            ));
        }
        return transactions;
    }
}
