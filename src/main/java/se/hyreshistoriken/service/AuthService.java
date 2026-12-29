package se.hyreshistoriken.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import se.hyreshistoriken.dto.LoginRequest;
import se.hyreshistoriken.dto.LoginResponse;
import se.hyreshistoriken.dto.RegisterRequest;
import se.hyreshistoriken.dto.TenantResponse;
import se.hyreshistoriken.entity.Tenant;
import se.hyreshistoriken.exception.EmailAlreadyExistsException;
import se.hyreshistoriken.exception.InvalidCredentialsException;
import se.hyreshistoriken.repository.TenantRepository;

/**
 * Handles registration and login of tenants.
 * Passwords are hashed before they are stored and are never returned.
 * Login gives the same error for an unknown email and a wrong password,
 * so the response never reveals which accounts exist.
 */
@Service
public class AuthService {

    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(TenantRepository tenantRepository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.tenantRepository = tenantRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public TenantResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());

        if (tenantRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        String passwordHash = passwordEncoder.encode(request.password());
        Tenant saved = tenantRepository.save(new Tenant(request.name().trim(), email, passwordHash));

        return toResponse(saved);
    }

    public LoginResponse login(LoginRequest request) {
        String email = normalizeEmail(request.email());

        Tenant tenant = tenantRepository.findByEmail(email)
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), tenant.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        String token = tokenService.createToken(tenant);
        return new LoginResponse(token, "Bearer", toResponse(tenant));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }

    private TenantResponse toResponse(Tenant tenant) {
        return new TenantResponse(tenant.getId(), tenant.getName(), tenant.getEmail());
    }
}