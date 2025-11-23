package com.gdg.oauthgoogleloginexample.dto.accountDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class AccountSaveRequestDto {
    private Long accountId;
    @NotBlank(message = "이름은 필수입니다.")
    private String accountName;
    @NotBlank(message = "계좌번호는 필수입니다.")
    private String accountNum;
    @NotNull(message = "잔액을 입력해주세요.")
    private Long balance;
    @NotNull(message = "유저아이디는 필수입니다.")
    private Long userId;
}
