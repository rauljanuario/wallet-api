package com.januario.wallet_api.services;

import com.januario.wallet_api.dtos.accountDTO.GetSimpleInfoDTO;
import com.januario.wallet_api.dtos.accountDTO.GetCompleteInfoDTO;
import com.januario.wallet_api.dtos.accountDTO.PostAccountDTO;
import com.januario.wallet_api.exceptions.ErrorCreateAccount;
import com.januario.wallet_api.models.Account;
import com.januario.wallet_api.repositories.AccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository, PasswordEncoder passwordEncoder){
        this.accountRepository=accountRepository;
        this.passwordEncoder=passwordEncoder;

    }

    public GetSimpleInfoDTO createAccount (PostAccountDTO data) throws ErrorCreateAccount{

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

    public List<GetSimpleInfoDTO> getAllAccounts (){
        return accountRepository.findAll().stream()
                .map(account -> new GetSimpleInfoDTO(
                        account.getId(),
                        account.getHolderName(),
                        account.getRole()))
                .toList();
    }

    public GetSimpleInfoDTO getSimpleInfoAccount (Account account){
        return convertToGetAccountDTO(account);
    }

    public GetCompleteInfoDTO getCompleteInfoAccount (Account account){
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

    private GetSimpleInfoDTO convertToGetAccountDTO(Account account) {
        return new GetSimpleInfoDTO(account.getId(), account.getHolderName(), account.getRole());
    }

    private GetCompleteInfoDTO convertToGetInfoDTO(Account account) {
        return new GetCompleteInfoDTO(
                account.getId(),
                account.getHolderName(),
                account.getCpf(),
                account.getBalance(),
                account.getRole(),
                account.isActive()
        );
    }
}
