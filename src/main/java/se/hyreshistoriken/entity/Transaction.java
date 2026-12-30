package se.hyreshistoriken.entity;

import jakarta.persistence.*;
import se.hyreshistoriken.bank.BankTransaction;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "bank_connection_id", nullable = false)
    private BankConnection bankConnection;

    @Column(nullable = false)
    private String externalId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BankTransaction.Direction direction;

    private String recipientName;
    private String recipientAccount;

    protected Transaction() {
    }

    public Transaction(BankConnection bankConnection, BankTransaction bankTransaction) {
        this.bankConnection = bankConnection;
        this.externalId = bankTransaction.externalId();
        this.date = bankTransaction.date();
        this.amount = bankTransaction.amount();
        this.direction = bankTransaction.direction();
        this.recipientName = bankTransaction.recipientName();
        this.recipientAccount = bankTransaction.recipientAccount();
    }
    
    public Long getId() { return id; }
    public BankConnection getBankConnection() { return bankConnection; }
    public String getExternalId() { return externalId; }
    public LocalDate getDate() { return date; }
    public BigDecimal getAmount() { return amount; }
    public BankTransaction.Direction getDirection() { return direction; }
    public String getRecipientName() { return recipientName; }
    public String getRecipientAccount() { return recipientAccount; }
}