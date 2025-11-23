package com.gdg.oauthgoogleloginexample.controller;

import com.gdg.oauthgoogleloginexample.dto.accountDto.AccountInfoResponseDto;
import com.gdg.oauthgoogleloginexample.dto.accountDto.AccountSaveRequestDto;
import com.gdg.oauthgoogleloginexample.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountInfoResponseDto> postAccount(@RequestBody AccountSaveRequestDto accountSaveRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.postAccount(accountSaveRequestDto));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountInfoResponseDto> getAccount(@PathVariable Long accountId) {
        return ResponseEntity.status(HttpStatus.OK).body(accountService.getAccount(accountId));
    }

    @GetMapping
    public ResponseEntity<List<AccountInfoResponseDto>> getAllAccount() {
        return ResponseEntity.status(HttpStatus.OK).body(accountService.getAllAccounts());
    }

    @PatchMapping("/{accountId}")
    public ResponseEntity<AccountInfoResponseDto> updateAccount(@PathVariable Long accountId,
                                                                @Valid @RequestBody AccountSaveRequestDto accountSaveRequestDto) {
        return ResponseEntity.status(HttpStatus.OK).body(accountService.updateAccount(accountId, accountSaveRequestDto));
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<AccountInfoResponseDto> deleteAccount(@PathVariable Long accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
