package se.hyreshistoriken.dto;

public record TenantResponse(
        Long id,
        String name,
        String email
) {
}