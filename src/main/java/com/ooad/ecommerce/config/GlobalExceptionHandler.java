package com.ooad.ecommerce.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.multipart.MultipartException;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleException(Exception exception, HttpServletRequest request, Model model) {
        logger.error("Unhandled exception for {}", request.getRequestURI(), exception);
        model.addAttribute("timestamp", java.time.LocalDateTime.now());
        model.addAttribute("status", 500);
        model.addAttribute("error", "Internal Server Error");
        model.addAttribute("message", getRootMessage(exception));
        model.addAttribute("path", request.getRequestURI());
        model.addAttribute("exceptionClass", exception.getClass().getName());
        model.addAttribute("trace", buildTrace(exception));
        return "error";
    }

    @ExceptionHandler({IllegalArgumentException.class, MultipartException.class, DataIntegrityViolationException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBadRequest(Exception exception, HttpServletRequest request, Model model) {
        logger.warn("Bad request on {}", request.getRequestURI(), exception);
        model.addAttribute("timestamp", java.time.LocalDateTime.now());
        model.addAttribute("status", 400);
        model.addAttribute("error", "Bad Request");
        model.addAttribute("message", getRootMessage(exception));
        model.addAttribute("path", request.getRequestURI());
        model.addAttribute("exceptionClass", exception.getClass().getName());
        model.addAttribute("trace", buildTrace(exception));
        return "error";
    }

    private String getRootMessage(Throwable throwable) {
        Throwable current = throwable;
        while (current.getCause() != null && current.getCause() != current) {
            current = current.getCause();
        }
        String message = current.getMessage();
        return message == null || message.isBlank() ? throwable.getMessage() : message;
    }

    private String buildTrace(Throwable throwable) {
        StringBuilder trace = new StringBuilder();
        for (StackTraceElement element : throwable.getStackTrace()) {
            trace.append(element).append(System.lineSeparator());
        }
        return trace.toString();
    }
}
