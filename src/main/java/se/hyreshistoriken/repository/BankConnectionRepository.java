package se.hyreshistoriken.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.hyreshistoriken.entity.BankConnection;
import java.util.Optional;

public interface BankConnectionRepository extends JpaRepository<BankConnection, Long> {

    Optional<BankConnection> findByTenantId(Long tenantId);
}