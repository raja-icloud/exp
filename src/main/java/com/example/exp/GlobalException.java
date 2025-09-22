package com.example.exp;

import java.util.logging.Logger;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
    // Logger logger = Logger.getLogger(GlobalException.class.getName());

    // @ExceptionHandler(IllegalArgumentException.class)
    // public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
    //     logger.warning("IllegalArgumentException occurred: " + ex.getMessage());
    //     return ResponseEntity.badRequest().body(ex.getMessage());
    // }

    // @ExceptionHandler(ArithmeticException.class)
    // public ResponseEntity<String> handleArithmeticException(ArithmeticException ex) {
    //     logger.warning("ArithmeticException occurred: " + ex.getMessage());
    //     return ResponseEntity.badRequest().body("Error: Division by zero is not allowed!");
    // }

    // @ExceptionHandler(Exception.class)
    // public ResponseEntity<String> handleGeneralException(Exception ex) {
    //     logger.warning("An unexpected error occurred: " + ex.getMessage());
    //     return ResponseEntity.status(500).body("An unexpected error occurred: " + ex.getMessage());
    // }
}
