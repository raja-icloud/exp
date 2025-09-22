package com.example.exp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// custom exception class
class CustomException extends RuntimeException {
    public CustomException(String message) {
        super(message);
    }
}


@RestController
public class CalcController {
    
    @GetMapping("/calc1")
    public ResponseEntity<?> calculate(@RequestParam Long num1, @RequestParam Long num2) {
        Long result = num1 / num2;
        return ResponseEntity.ok().body(result);
    }

    @GetMapping("/calc2")
    public ResponseEntity<?> calculate(@RequestParam Long num1, @RequestParam Long num2, @RequestParam(required = false) Long num3) {
        // if(num3 == null) {
        //     throw new CustomException("num3 cannot be null");
        // }
        Long result = num1 / num2 / num3;
        return ResponseEntity.ok().body(result);
    }

    // // Local exception handler
    // @ExceptionHandler(Exception.class)
    // public ResponseEntity<String> handleArithmeticException(Exception ex) {
    //     return ResponseEntity.badRequest().body("Error: Division by zero is not allowed!");
    // }
    
}
