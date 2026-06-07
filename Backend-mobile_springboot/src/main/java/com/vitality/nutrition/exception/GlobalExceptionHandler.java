package com.vitality.nutrition.exception;

import com.vitality.nutrition.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        FieldError firstError = ex.getBindingResult().getFieldErrors().stream().findFirst().orElse(null);
        String field = firstError != null ? firstError.getField() : "";
        String message = firstError != null ? firstError.getDefaultMessage() : "Validation error";
        
        String errorCode = "VALIDATION_ERROR";
        if ("email".equals(field)) {
            errorCode = "INVALID_EMAIL";
        } else if ("password".equals(field)) {
            errorCode = "INVALID_PASSWORD";
        } else if ("name".equals(field) || "username".equals(field)) {
            errorCode = "INVALID_USERNAME";
        } else if ("title".equals(field) || "mealName".equals(field)) {
            errorCode = "INVALID_MEAL_NAME";
        } else if ("calories".equals(field)) {
            errorCode = "INVALID_CALORIES";
        } else if ("date".equals(field)) {
            errorCode = "INVALID_DATE";
        }

        ErrorResponse response = new ErrorResponse(
                false,
                errorCode,
                message,
                DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        String msg = ex.getMessage();
        String errorCode = "BAD_REQUEST";
        if (msg != null) {
            if (msg.toLowerCase().contains("email")) {
                errorCode = "INVALID_EMAIL";
            } else if (msg.toLowerCase().contains("password")) {
                errorCode = "INVALID_PASSWORD";
            } else if (msg.toLowerCase().contains("user") || msg.toLowerCase().contains("username")) {
                errorCode = "INVALID_USERNAME";
            }
        }
        ErrorResponse response = new ErrorResponse(
                false,
                errorCode,
                msg != null ? msg : "Bad request",
                DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException ex) {
        ErrorResponse response = new ErrorResponse(
                false,
                "INVALID_CREDENTIALS",
                "Invalid email or password",
                DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        String msg = ex.getMessage();
        String errorCode = "BAD_REQUEST";
        String userMsg = "Invalid input format.";
        if (msg != null && msg.contains("java.time.LocalDate")) {
            errorCode = "INVALID_DATE";
            userMsg = "Invalid date format.";
        }
        ErrorResponse response = new ErrorResponse(
                false,
                errorCode,
                userMsg,
                DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        ErrorResponse response = new ErrorResponse(
                false,
                "INTERNAL_SERVER_ERROR",
                "Something went wrong. Try again.",
                DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
