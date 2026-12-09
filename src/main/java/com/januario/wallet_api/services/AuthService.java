package com.januario.wallet_api.services;

import com.januario.wallet_api.dtos.accountDTO.LoginResponseDTO;
import com.januario.wallet_api.dtos.accountDTO.PostLoginDTO;
import com.januario.wallet_api.models.Account;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager manager;
    private final TokenService tokenService;

    public AuthService(AuthenticationManager manager, TokenService tokenService){
        this.manager = manager;
        this.tokenService = tokenService;
    }

    public LoginResponseDTO createLogin (PostLoginDTO data) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(data.cpf(), data.password());

        var authentication = manager.authenticate(authenticationToken);

        Account account = (Account) authentication.getPrincipal();

        String tokenJWT = tokenService.generateToken(account);

        return new LoginResponseDTO(tokenJWT, account.getRole());
    }

}
