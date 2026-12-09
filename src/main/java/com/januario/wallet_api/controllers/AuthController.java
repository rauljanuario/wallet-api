package com.januario.wallet_api.controllers;

import com.januario.wallet_api.dtos.accountDTO.PostLoginDTO;
import com.januario.wallet_api.dtos.accountDTO.LoginResponseDTO;
import com.januario.wallet_api.models.Account;
import com.januario.wallet_api.services.AuthService;
import com.januario.wallet_api.services.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid PostLoginDTO data) {
        return ResponseEntity.ok(authService.createLogin(data));
    }

}
