package com.bank.profile.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.persistence.EntityNotFoundException;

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

    /**
     * Обрабатывает EntityNotFoundException и возвращает статус 404 Not Found.
     *
     * @param e Перехваченное исключение EntityNotFoundException.
     * @return ResponseEntity с сообщением об ошибке и статусом 404 Not Found.
     */
    // TODO про это исключение и общий хендлер уже писала, нет смысла его себе добавлять, когда оно уже есть
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFoundException(EntityNotFoundException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
}

