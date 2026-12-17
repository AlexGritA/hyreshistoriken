package se.hyreshistoriken.bank;

import java.util.List;

public interface BankDataProvider {

    List<BankTransaction> getTransactions(String accountNumber);

}
