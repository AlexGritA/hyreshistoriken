package se.hyreshistoriken.dto;

public record LoginResponse(
        String token,
        String tokenType,
        TenantResponse tenant
) {
}