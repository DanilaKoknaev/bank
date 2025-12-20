package com.bank.profile.feign;

import com.bank.profile.dto.AccountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Feign Client для микросервиса account
 */
@FeignClient(name = "account-service", url = "http://localhost:8085", path = "/api/account/details")
public interface AccountFeignClient {

    /**
     * Получение AccountDto по ID
     *
     * @param accountId идентификатор Account
     * @return ResponseEntity с AccountDto
     */
    @GetMapping("/{accountId}")
    ResponseEntity<AccountDto> getAccountById(@PathVariable("accountId") Long accountId);

    /**
     * Получение списка AccountDto по списку ID
     *
     * @param accountIds список идентификаторов
     * @return ResponseEntity со списком AccountDto
     */
    @GetMapping("/read/all")
    ResponseEntity<List<AccountDto>> getAccountByIds(@RequestParam("ids") List<Long> accountIds);
}
