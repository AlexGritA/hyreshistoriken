package se.hyreshistoriken.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Data a tenant sends when logging in.
 */
public record LoginRequest(
        @NotBlank @Email String email,
        @NotBlank String password
) {
}