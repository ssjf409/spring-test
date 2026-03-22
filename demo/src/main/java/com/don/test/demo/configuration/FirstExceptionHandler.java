package com.don.test.demo.configuration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@Slf4j
@Order(2) // 우선순위 낮을 수록 먼저 확인
@RestControllerAdvice
public class FirstExceptionHandler {

    private final String HANDLER_NAME = "[FirstExceptionHandler] ";

    @ExceptionHandler(IOException.class)
    public ResponseEntity<String> handle(IOException exception) {
        String message = HANDLER_NAME + exception.getClass().getSimpleName();
        log.info(message);
        return ResponseEntity.ok(message);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handle(RuntimeException exception) {
        String message = HANDLER_NAME + exception.getClass().getSimpleName();
        log.info(message);
        return ResponseEntity.ok(message);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handle(Exception exception) {
        String message = HANDLER_NAME + exception.getClass().getSimpleName();
        log.info(message);
        return ResponseEntity.ok(message);
    }
}
