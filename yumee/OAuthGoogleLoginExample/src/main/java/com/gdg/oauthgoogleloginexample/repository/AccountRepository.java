package com.gdg.oauthgoogleloginexample.repository;

import com.gdg.oauthgoogleloginexample.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
