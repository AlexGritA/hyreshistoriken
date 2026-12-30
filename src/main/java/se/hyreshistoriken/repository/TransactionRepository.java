package se.hyreshistoriken.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.hyreshistoriken.entity.BankConnection;
import se.hyreshistoriken.entity.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByBankConnectionOrderByDateAsc(BankConnection bankConnection);
    boolean existsByBankConnectionAndExternalId(BankConnection bankConnection, String externalId);
}