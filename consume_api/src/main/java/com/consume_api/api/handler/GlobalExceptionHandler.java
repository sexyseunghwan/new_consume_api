package com.consume_api.api.handler;

import com.consume_api.api.enums.PublicStatus;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.OK)
    public PublicStatus handleAllExceptions(Exception e, HttpServletRequest request) {
        String method = request.getMethod();
        String path = request.getRequestURI();

        log.error("[GlobalExceptionHandler::handleAllExceptions][{}//{}] {}", method, path, e.getMessage(), e);
        return PublicStatus.SERVER_ERR;
    }
}
