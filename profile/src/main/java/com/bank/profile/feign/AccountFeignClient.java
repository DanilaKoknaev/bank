package com.bank.profile.feign;

import com.bank.profile.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountFeignClient {

    @GetMapping("/api/account/{accountId}")
    AccountDto getAccountById(@PathVariable("accountId") Long accountId);

    @GetMapping("/api/account/by-ids")
    List<AccountDto> getAccountByIds(@PathVariable("accountIds")List<Long> accountIds);
}
