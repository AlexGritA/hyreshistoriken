package se.hyreshistoriken.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.hyreshistoriken.bank.BankDataProvider;
import se.hyreshistoriken.bank.BankTransaction;
import se.hyreshistoriken.dto.BankConnectionResponse;
import se.hyreshistoriken.dto.ConnectBankRequest;
import se.hyreshistoriken.entity.BankConnection;
import se.hyreshistoriken.entity.Tenant;
import se.hyreshistoriken.entity.Transaction;
import se.hyreshistoriken.exception.InvalidCredentialsException;
import se.hyreshistoriken.repository.BankConnectionRepository;
import se.hyreshistoriken.repository.TenantRepository;
import se.hyreshistoriken.repository.TransactionRepository;

@Service
public class BankService {

    private final TenantRepository tenantRepository;
    private final BankConnectionRepository bankConnectionRepository;
    private final TransactionRepository transactionRepository;
    private final BankDataProvider bankDataProvider;

    public BankService(TenantRepository tenantRepository,
                       BankConnectionRepository bankConnectionRepository,
                       TransactionRepository transactionRepository,
                       BankDataProvider bankDataProvider) {
        this.tenantRepository = tenantRepository;
        this.bankConnectionRepository = bankConnectionRepository;
        this.transactionRepository = transactionRepository;
        this.bankDataProvider = bankDataProvider;
    }

    @Transactional
    public BankConnectionResponse connect(Long tenantId, ConnectBankRequest request) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(InvalidCredentialsException::new);

        BankConnection connection = bankConnectionRepository.findByTenantId(tenantId)
                .orElseGet(() -> bankConnectionRepository.save(
                        new BankConnection(tenant, request.accountNumber().trim())));

        int saved = 0;
        for (BankTransaction bankTransaction : bankDataProvider.getTransactions(connection.getAccountNumber())) {
            if (!transactionRepository.existsByBankConnectionAndExternalId(connection, bankTransaction.externalId())) {
                transactionRepository.save(new Transaction(connection, bankTransaction));
                saved++;
            }
        }

        return new BankConnectionResponse(connection.getAccountNumber(), connection.getConnectedAt(), saved);
    }
}