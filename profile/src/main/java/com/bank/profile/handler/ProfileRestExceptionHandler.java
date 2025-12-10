package com.bank.profile.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Глобальный обработчик исключений для микросервиса profile.
 */
@ControllerAdvice
public class ProfileRestExceptionHandler {

    /**
     * Обрабатывает IllegalArgumentException и возвращает статус 400 Bad Request.
     *
     * @param ex Перехваченное исключение IllegalArgumentException.
     * @return ResponseEntity с сообщением об ошибке и статусом 400 Bad Request.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}





