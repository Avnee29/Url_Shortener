package com.bdhruv.UShort.web;


import com.bdhruv.UShort.domain.exceptions.ShortUrlNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(value = ShortUrlNotFoundException.class)
    String handleShortUrlNotFoundException(HttpServletRequest req, ShortUrlNotFoundException ex){
        log.error("Short Url Not Found : {}", ex.getMessage());
        return "error/404";
    }

    @ExceptionHandler(Exception.class)
    String handleException(HttpServletRequest req, Exception ex){
        log.error("Exception : {}", ex.getMessage());
        return "error/500";
    }
}
