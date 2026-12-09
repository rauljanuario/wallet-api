package com.januario.wallet_api.controllers;


import com.januario.wallet_api.dtos.accountDTO.GetAccountDTO;
import com.januario.wallet_api.dtos.accountDTO.GetInfoDTO;
import com.januario.wallet_api.dtos.accountDTO.PostAccountDTO;
import com.januario.wallet_api.models.Account;
import com.januario.wallet_api.repositories.AccountRepository;
import com.januario.wallet_api.services.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController (AccountService accountService){
        this.accountService = accountService;
    }


    @PostMapping()
    public ResponseEntity<GetAccountDTO> createAccount (@RequestBody @Validated PostAccountDTO data) {
        return ResponseEntity.ok(accountService.createAccount(data));
    }

    @GetMapping
    public ResponseEntity<List<GetAccountDTO>> getAllAccounts (){
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping("/simple-info")
    public ResponseEntity<GetAccountDTO> getSimpleInfoAccount (@AuthenticationPrincipal Account account){
        return ResponseEntity.ok(accountService.getSimpleInfoAccount(account));
    }

    @GetMapping("/complete-info")
    public ResponseEntity<GetInfoDTO> getCompleteInfoAccount (@AuthenticationPrincipal Account account){
        return ResponseEntity.ok(accountService.getCompleteInfoAccount(account));
    }

    @PutMapping("/{id}")
    public void deleteAccount (@PathVariable Long id){
        accountService.delete(id);
    }




}
