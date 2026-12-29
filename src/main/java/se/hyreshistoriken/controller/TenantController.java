package se.hyreshistoriken.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.hyreshistoriken.dto.TenantResponse;
import se.hyreshistoriken.service.TenantService;

@RestController
@RequestMapping("/api")
public class TenantController {

    private final TenantService tenantService;

    public TenantController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @GetMapping("/me")
    public ResponseEntity<TenantResponse> me(@AuthenticationPrincipal Jwt jwt) {
        Long tenantId = Long.valueOf(jwt.getSubject());
        return ResponseEntity.ok(tenantService.getById(tenantId));
    }
}