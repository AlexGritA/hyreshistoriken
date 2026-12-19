package se.hyreshistoriken.dto;

/**
 * Tenant data that is safe to send out of the system.
 * The password hash is never included.
 */
public record TenantResponse(
        Long id,
        String name,
        String email
) {
}