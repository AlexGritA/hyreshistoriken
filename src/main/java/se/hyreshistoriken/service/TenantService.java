package se.hyreshistoriken.service;

import org.springframework.stereotype.Service;
import se.hyreshistoriken.dto.TenantResponse;
import se.hyreshistoriken.entity.Tenant;
import se.hyreshistoriken.exception.InvalidCredentialsException;
import se.hyreshistoriken.repository.TenantRepository;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public TenantResponse getById(Long id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(InvalidCredentialsException::new);
        return new TenantResponse(tenant.getId(), tenant.getName(), tenant.getEmail());
    }
}