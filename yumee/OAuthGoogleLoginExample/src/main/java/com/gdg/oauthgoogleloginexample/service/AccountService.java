package com.gdg.oauthgoogleloginexample.service;

import com.gdg.oauthgoogleloginexample.domain.Account;
import com.gdg.oauthgoogleloginexample.domain.User;
import com.gdg.oauthgoogleloginexample.dto.accountDto.AccountInfoResponseDto;
import com.gdg.oauthgoogleloginexample.dto.accountDto.AccountSaveRequestDto;
import com.gdg.oauthgoogleloginexample.exception.CustomErrorCode;
import com.gdg.oauthgoogleloginexample.exception.CustomException;
import com.gdg.oauthgoogleloginexample.repository.AccountRepository;
import com.gdg.oauthgoogleloginexample.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Transactional
    public AccountInfoResponseDto postAccount(AccountSaveRequestDto accountSaveRequestDto) {
        User user = userRepository.findById(accountSaveRequestDto.getUserId())
                .orElseThrow(() -> new CustomException(CustomErrorCode.USER_NOT_FOUND_EXCEPTION));

        Account account = Account.builder()
                .accountName(accountSaveRequestDto.getAccountName())
                .accountNum(accountSaveRequestDto.getAccountNum())
                .balance(accountSaveRequestDto.getBalance())
                .user(user)
                .build();

        accountRepository.save(account);

        return AccountInfoResponseDto.from(account);
    }

    @Transactional(readOnly = true)
    public AccountInfoResponseDto getAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new CustomException(CustomErrorCode.ACCOUNT_NOT_FOUND_EXCEPTION));

        return AccountInfoResponseDto.from(account);
    }

    @Transactional(readOnly = true)
    public List<AccountInfoResponseDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(AccountInfoResponseDto::from)
                .toList();
    }

    @Transactional
    public AccountInfoResponseDto updateAccount(Long accountId, AccountSaveRequestDto accountSaveRequestDto) {
        User user = userRepository.findById(accountSaveRequestDto.getUserId())
                .orElseThrow(() -> new CustomException(CustomErrorCode.USER_NOT_FOUND_EXCEPTION));

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new CustomException(CustomErrorCode.ACCOUNT_NOT_FOUND_EXCEPTION));

        account.update(accountSaveRequestDto.getAccountName(), accountSaveRequestDto.getAccountNum(), accountSaveRequestDto.getBalance(), user);

        return AccountInfoResponseDto.from(account);
    }

    @Transactional
    public void deleteAccount(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new CustomException(CustomErrorCode.ACCOUNT_NOT_FOUND_EXCEPTION));

        accountRepository.delete(account);
    }
}
