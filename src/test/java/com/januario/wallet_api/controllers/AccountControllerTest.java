package com.januario.wallet_api.controllers;

import com.januario.wallet_api.dtos.accountDTO.GetCompleteInfoDTO;
import com.januario.wallet_api.dtos.accountDTO.GetSimpleInfoDTO;
import com.januario.wallet_api.dtos.accountDTO.PostAccountDTO;
import com.januario.wallet_api.models.Account;
import com.januario.wallet_api.models.UserRole;
import com.januario.wallet_api.services.AccountService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

    @InjectMocks
    private AccountController accountController;

    @Mock
    private AccountService accountService;


    @Test
    @DisplayName("Return a new account")
    void createAccount_WithValidData_ReturnAGetDTO() {

        // ARRANGE
        PostAccountDTO input =
                new PostAccountDTO("Raul", "11122233345", "raul123", UserRole.ROLE_ADMIN);

        GetSimpleInfoDTO output = new GetSimpleInfoDTO(1L, "Raul", UserRole.ROLE_ADMIN);

        Mockito.when(accountService.createAccount(input)).thenReturn(output);

        // ACT
        var result = accountController.createAccount(input);

        // ASSERT
        Assertions.assertEquals(HttpStatus.OK, result.getStatusCode());
        Assertions.assertNotNull(result.getBody());
        Assertions.assertEquals(output.holderName(), result.getBody().holderName());
        Assertions.assertEquals(output.id(), result.getBody().id());
        Assertions.assertEquals(output.role(), result.getBody().role());

    }

    @Test
    @DisplayName("Return a accounts list")
    void getAllAccounts_WithValidData_ReturnANewAccountList() {

        // ARRANGE
        Account input = new Account();
        input.setHolderName("Raul");
        input.setId(1L);
        input.setRole(UserRole.ROLE_ADMIN);

        List<GetSimpleInfoDTO> output = List.of(
                new GetSimpleInfoDTO(input.getId(), input.getHolderName(), input.getRole())
        );
        Mockito.when(accountService.getAllAccounts()).thenReturn(output);

        // ACT
        var result = accountController.getAllAccounts();

        // ASSERT
        GetSimpleInfoDTO firstData = result.getBody().get(0);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.getBody().size());
        Assertions.assertEquals(HttpStatus.OK, result.getStatusCode());
        Assertions.assertEquals(output.getFirst().holderName(), firstData.holderName());
        Assertions.assertEquals(output.getFirst().id(), firstData.id());
        Assertions.assertEquals(output.getFirst().role(), firstData.role());
        Mockito.verify(accountService, Mockito.times(1)).getAllAccounts();

    }

    @Test
    @DisplayName("Return simple info of a new account created")
    void getMyData_WithValidData_ReturnSpecificNewAccountInfos() {

        // ARRANGE
        Account input = new Account();
        input.setId(1L);
        input.setHolderName("Raul");
        input.setRole(UserRole.ROLE_USER);
        GetSimpleInfoDTO output =
                new GetSimpleInfoDTO(input.getId(), input.getHolderName(), input.getRole());
        Mockito.when(accountService.getSimpleInfoAccount(input)).thenReturn(output);

        // ACT
        var result = accountController.getSimpleInfoAccount(input);

        // ASSERT
        Assertions.assertNotNull(result);
        Assertions.assertEquals(HttpStatus.OK, result.getStatusCode());
        Assertions.assertEquals(input.getHolderName(), result.getBody().holderName());
        Assertions.assertEquals(input.getId(), result.getBody().id());
        Assertions.assertEquals(input.getRole(), result.getBody().role());

    }

    @Test
    @DisplayName("Return all info of a new account created")
    void getCompleteInfoAccount_WithValidData_ReturnAllNewAccountInfos() {

        // ARRANGE
        Account input = new Account();
        input.setHolderName("Raul");
        input.setId(1L);
        input.setCpf("11122233344");
        input.setActive(true);
        input.setRole(UserRole.ROLE_USER);
        input.setBalance(BigDecimal.valueOf(1000));

        GetCompleteInfoDTO output = new GetCompleteInfoDTO(
                input.getId(),
                input.getHolderName(),
                input.getCpf(),
                input.getBalance(),
                input.getRole(),
                input.isActive()
        );
        Mockito.when(accountService.getCompleteInfoAccount(input)).thenReturn(output);

        // ACT
        var result = accountController.getCompleteInfoAccount(input);

        // ASSERT
        Assertions.assertNotNull(result);
        Assertions.assertEquals(HttpStatus.OK, result.getStatusCode());
        Assertions.assertEquals(input.getHolderName(), result.getBody().holderName());
        Assertions.assertEquals(input.getId(), result.getBody().id());
        Assertions.assertEquals(input.getCpf(), result.getBody().cpf());
        Assertions.assertEquals(input.isActive(), result.getBody().active());
        Assertions.assertEquals(input.getRole(), result.getBody().role());
        Assertions.assertEquals(input.getBalance(), result.getBody().balance());


    }

    @Test
    @DisplayName("Return a false active")
    void deleteNewAccount_WithValidData_ReturnFalseActive() {

        // ACT
        accountController.deleteAccount(1L);

        // ASSERT
        Mockito.verify(accountService, Mockito.times(1)).delete(1L);

    }
}