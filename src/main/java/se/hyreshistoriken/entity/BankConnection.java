package se.hyreshistoriken.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bank_connection")
public class BankConnection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "tenant_id", nullable = false, unique = true)
    private Tenant tenant;

    @Column(nullable = false)
    private String accountNumber;

    @Column(nullable = false, updatable = false)
    private LocalDateTime connectedAt;

    protected BankConnection() {
    }

    public BankConnection(Tenant tenant, String accountNumber) {
        this.tenant = tenant;
        this.accountNumber = accountNumber;
    }

    @PrePersist
    void onCreate() {
        connectedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Tenant getTenant() { return tenant; }
    public String getAccountNumber() { return accountNumber; }
    public LocalDateTime getConnectedAt() { return connectedAt; }
}