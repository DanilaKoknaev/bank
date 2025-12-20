package com.bank.profile.controller;

import com.bank.profile.dto.AccountDto;
import com.bank.profile.service.ProfileAccountDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

/**
 * Контроллер для работы с деталями аккаунтов через Feign клиент
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/account")
public class AccountController {

    private final ProfileAccountDetailsService accountDetailsService;

    /**
     * Получить детали аккаунта по ID
     *
     * @param id идентификатор аккаунта
     * @return {@link ResponseEntity} с {@link AccountDto} или 404 если не найден
     */
    @GetMapping("/details/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable("id") Long id) {
        final Optional<AccountDto> account = accountDetailsService.getAccountDetailsById(id);
        return account.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Получить детали аккаунтов по списку ID
     *
     * @param ids список идентификаторов аккаунтов
     * @return {@link ResponseEntity} со списком {@link AccountDto}
     */
    @GetMapping("/read/all")
    public ResponseEntity<List<AccountDto>> getAccountsByIds(@RequestParam("ids") List<Long> ids) {
        final List<AccountDto> accounts = accountDetailsService.getAccountDetailsByIds(ids);
        return ResponseEntity.ok(accounts);
    }
}
