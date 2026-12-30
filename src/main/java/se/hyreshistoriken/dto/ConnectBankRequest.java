package se.hyreshistoriken.dto;

import jakarta.validation.constraints.NotBlank;

public record ConnectBankRequest(
        @NotBlank String accountNumber
) {
}