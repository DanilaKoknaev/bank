package com.bank.profile.feign;

import com.bank.profile.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Feign Client для микросервиса account
 */
@FeignClient(name = "ACCOUNT-SERVICE", url = "/api/account")
public interface AccountFeignClient {

    /**
     * Получение AccountDto по ID
     *
     * @param accountId идентификатор Account
     * @return AccountDto
     */
    @GetMapping("/{accountId}")
    AccountDto getAccountById(@PathVariable("accountId") Long accountId);

    /**
     * Получение списка AccountDto по списку ID
     *
     * @param accountIds список идентификаторов
     * @return список AccountDto
     */
    @GetMapping("/by-ids")
    List<AccountDto> getAccountByIds(@RequestParam("accountIds") List<Long> accountIds);
}
