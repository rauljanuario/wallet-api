package com.januario.wallet_api.services;

import com.januario.wallet_api.dtos.accountDTO.GetAccountDTO;
import com.januario.wallet_api.dtos.accountDTO.GetInfoDTO;
import com.januario.wallet_api.dtos.accountDTO.PostAccountDTO;
import com.januario.wallet_api.exceptions.ErrorCreateAccount;
import com.januario.wallet_api.models.Account;
import com.januario.wallet_api.repositories.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository, PasswordEncoder passwordEncoder){
        this.accountRepository=accountRepository;
        this.passwordEncoder=passwordEncoder;

    }

    public GetAccountDTO createAccount (PostAccountDTO data) throws ErrorCreateAccount{

        validateCpfAlreadyExists(data.cpf());

        var newAccount = new Account();
        newAccount.setHolderName(data.holderName());
        newAccount.setCpf(data.cpf());
        newAccount.setRole(data.role());

        String hashPassword = passwordEncoder.encode(data.password());
        newAccount.setPassword(hashPassword);

        accountRepository.save(newAccount);

        return convertToGetAccountDTO(newAccount);
    }

    public List<GetAccountDTO> getAllAccounts (){
        return accountRepository.findAll().stream()
                .map(account -> new GetAccountDTO(
                        account.getId(),
                        account.getHolderName(),
                        account.getRole()))
                .toList();
    }

    public GetAccountDTO getSimpleInfoAccount (Account account){
        return convertToGetAccountDTO(account);
    }

    public GetInfoDTO getCompleteInfoAccount (Account account){
        return convertToGetInfoDTO(account);
    }


    public void delete (Long id){

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setActive(false);

        accountRepository.save(account);

    }

    private void validateCpfAlreadyExists(String cpf) throws ErrorCreateAccount {
        if (accountRepository.existsByCpf(cpf)) {
            throw new ErrorCreateAccount("This CPF already exists");
        }
    }

    private GetAccountDTO convertToGetAccountDTO(Account account) {
        return new GetAccountDTO(account.getId(), account.getHolderName(), account.getRole());
    }

    private GetInfoDTO convertToGetInfoDTO(Account account) {
        return new GetInfoDTO(
                account.getId(),
                account.getHolderName(),
                account.getCpf(),
                account.getBalance(),
                account.getRole(),
                account.isActive()
        );
    }
}
