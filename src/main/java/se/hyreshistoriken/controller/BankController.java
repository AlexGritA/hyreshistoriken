package se.hyreshistoriken.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.hyreshistoriken.dto.BankConnectionResponse;
import se.hyreshistoriken.dto.ConnectBankRequest;
import se.hyreshistoriken.service.BankService;

@RestController
@RequestMapping("/api/bank")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/connect")
    public ResponseEntity<BankConnectionResponse> connect(@AuthenticationPrincipal Jwt jwt,
                                                          @Valid @RequestBody ConnectBankRequest request) {
        Long tenantId = Long.valueOf(jwt.getSubject());   // who is logged in, from the token
        return ResponseEntity.ok(bankService.connect(tenantId, request));
    }
}