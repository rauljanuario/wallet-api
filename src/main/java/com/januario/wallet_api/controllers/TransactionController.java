package com.januario.wallet_api.controllers;

import com.januario.wallet_api.dtos.transactionDTO.PostDepositDTO;
import com.januario.wallet_api.dtos.transactionDTO.DepositResponseDTO;
import com.januario.wallet_api.dtos.transactionDTO.TransactionResponseDTO;
import com.januario.wallet_api.dtos.transactionDTO.PostTransferDTO;
import com.januario.wallet_api.models.Account;
import com.januario.wallet_api.models.Transaction;
import com.januario.wallet_api.repositories.TransactionRepository;
import com.januario.wallet_api.services.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> createTransfer(@RequestBody @Valid PostTransferDTO data){
        return ResponseEntity.ok(transactionService.executeTransfer(data));
    }

    @PostMapping("/deposit")
    public ResponseEntity<DepositResponseDTO> createDeposit(@RequestBody @Valid PostDepositDTO data){
        return ResponseEntity.ok(transactionService.executeDeposit(data));
    }

    @GetMapping
    public List<TransactionResponseDTO> getAllTransactions(@AuthenticationPrincipal Account account){
        return ResponseEntity.ok(transactionService.getAllTransactions(account)).getBody();
        }
}
