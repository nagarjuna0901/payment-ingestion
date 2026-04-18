package com.lbg.payment.ingestion.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<?> handle404(AccountNotFoundException ex, HttpServletRequest req) {

        log.error("AccountNotFoundException | path={} | message={}",
                req.getRequestURI(),
                ex.getMessage());

        return error(404, "Account not found", ex.getMessage(), req.getRequestURI());
    }

    @ExceptionHandler(AccountSuspendedException.class)
    public ResponseEntity<?> handle422(AccountSuspendedException ex, HttpServletRequest req) {

        log.warn("AccountSuspendedException | path={} | message={}",
                req.getRequestURI(),
                ex.getMessage());

        return error(422, "Account suspended", ex.getMessage(), req.getRequestURI());
    }

    @ExceptionHandler(KafkaPublishException.class)
    public ResponseEntity<?> handleKafka(KafkaPublishException ex, HttpServletRequest req) {

        log.error("KafkaPublishException | path={} | message={}",
                req.getRequestURI(),
                ex.getMessage(),
                ex);

        return error(500, "Kafka publish failed", ex.getMessage(), req.getRequestURI());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneric(Exception ex, HttpServletRequest req) {

        log.error("Unhandled exception | path={} | message={}",
                req.getRequestURI(),
                ex.getMessage(),
                ex);

        return error(500, "Internal server error", ex.getMessage(), req.getRequestURI());
    }

    private ResponseEntity<?> error(int status, String error, String msg, String path) {

        log.info("Returning error response | status={} | error={} | path={}",
                status, error, path);

        return ResponseEntity.status(status).body(Map.of(
                "timestamp", Instant.now(),
                "status", status,
                "error", error,
                "message", msg,
                "path", path,
                "violations", List.of()
        ));
    }
}