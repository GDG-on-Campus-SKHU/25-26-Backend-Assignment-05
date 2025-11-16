package com.gdg.oauthgoogleloginexample.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor
public class Account {
    @Id
    @Column(name = "ACCOUNT_ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ACCOUNT_NAME", nullable = false)
    private String accountName;

    @Column(name = "ACCOUNT_NUM", nullable = false)
    private String accountNum;

    @Column(name = "ACCOUNT_BALANCE", nullable = false)
    private Long balance;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID", nullable = false)
    private User user;

    @Builder
    public Account(String accountName, String accountNum, Long balance, User user) {
        this.accountName = accountName;
        this.accountNum = accountNum;
        this.balance = balance;
        this.user = user;
    }

    public void update(String accountName, String accountNum, Long balance, User user) {
        this.accountName = accountName;
        this.accountNum = accountNum;
        this.balance = balance;
        this.user = user;
    }
}
