package com.don.test.demo.configuration;

import com.don.test.demo.exception.ChannelException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@Slf4j
@Order(1) // 우선순위 낮을 수록 먼저 확인
@RestControllerAdvice
public class SecondExceptionHandler {

    private final String HANDLER_NAME = "[SecondExceptionHandler] ";

    @ExceptionHandler(ChannelException.class)
    public ResponseEntity<String> handle(ChannelException exception) {
        String message = HANDLER_NAME + exception.getClass().getSimpleName();
        log.info(message);
        return ResponseEntity.ok(message);
    }

    @ExceptionHandler(IOException.class)
    public ResponseEntity<String> handle(IOException exception) {
        String message = HANDLER_NAME + exception.getClass().getSimpleName();
        log.info(message);
        return ResponseEntity.ok(message);
    }

//    @ExceptionHandler(RuntimeException.class)
//    public ResponseEntity<String> handle(RuntimeException exception) {
//        String message = HANDLER_NAME + exception.getClass().getSimpleName();
//        log.info(message);
//        return ResponseEntity.ok(message);
//    }
}
