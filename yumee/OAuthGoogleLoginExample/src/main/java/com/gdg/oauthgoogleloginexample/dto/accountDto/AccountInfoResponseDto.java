package com.gdg.oauthgoogleloginexample.dto.accountDto;

import com.gdg.oauthgoogleloginexample.domain.Account;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class AccountInfoResponseDto {
    private Long id;
    private String accountName;
    private String accountNum;
    private Long balance;
    private Long userId;

    public static AccountInfoResponseDto from(Account account) {
        return AccountInfoResponseDto.builder()
                .id(account.getId())
                .accountName(account.getAccountName())
                .accountNum(account.getAccountNum())
                .balance(account.getBalance())
                .userId(account.getUser().getId())
                .build();
    }
}