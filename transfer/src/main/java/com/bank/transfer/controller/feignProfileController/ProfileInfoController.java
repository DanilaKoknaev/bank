package com.bank.transfer.controller.feignProfileController;

import com.bank.transfer.dto.feignProfileDTO.AccountDetailsIdDto;
import com.bank.transfer.service.feingProfileService.ProfileInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Контроллер для получения информации из микросервиса profile
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/profile-info")
public class ProfileInfoController {

    private final ProfileInfoService profileInfoService;

    /**
     * Получить информацию об AccountDetails по ID
     * @param id идентификатор AccountDetails
     * @return {@link AccountDetailsIdDto}
     */
    //TODO часть урла /account-details можно вынести в общую часть
    @GetMapping("/account-details/{id}")
    public ResponseEntity<AccountDetailsIdDto> getAccountDetailsById(@PathVariable("id") Long id) {
        final AccountDetailsIdDto accountDetails = profileInfoService.getAccountDetailsInfo(id);
        return ResponseEntity.ok(accountDetails);
    }

    /**
     * Получить информацию об AccountDetails по списку ID
     * @param ids список идентификаторов
     * @return список {@link AccountDetailsIdDto}
     */
    @GetMapping("/account-details/batch")
    public ResponseEntity<List<AccountDetailsIdDto>> getAccountDetailsBatch(@RequestParam List<Long> ids) {
        final List<AccountDetailsIdDto> accountDetailsList = profileInfoService.getAccountDetailsInfoBatch(ids);
        return ResponseEntity.ok(accountDetailsList);
    }
}
