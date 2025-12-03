package com.bank.transfer.feignClient;

import com.bank.transfer.dto.feignProfileDTO.AccountDetailsIdDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Feign Client для микросервиса profile
 */
@FeignClient(
        name = "profile-app",  // имя из spring.application.name
        url = "${feign.client.profile.url}",  // оставляем настраиваемым
        path = "/api/profile"  // ⬅️ ДОБАВИТЬ ЭТО! Важный префикс!
)
public interface ProfileClient {

    /**
     * Получение AccountDetailsId по ID
     * @param id идентификатор AccountDetailsId
     * @return AccountDetailsIdDto
     */
    @GetMapping("/account/details/read/{id}")
    AccountDetailsIdDto getAccountDetailsById(@PathVariable("id") Long id);

    /**
     * Получение списка AccountDetailsId по списку ID
     * @param ids список идентификаторов
     * @return список AccountDetailsIdDto
     */
    @GetMapping("/account/details/read/all")
    List<AccountDetailsIdDto> getAccountDetailsBatch(@RequestParam("ids") List<Long> ids);
}
