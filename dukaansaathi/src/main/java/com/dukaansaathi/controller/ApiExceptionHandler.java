package com.dukaansaathi.controller;
import java.util.Map; import org.springframework.http.HttpStatus; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.ExceptionHandler; import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<Map<String,String>> badRequest(IllegalArgumentException ex){return ResponseEntity.badRequest().body(Map.of("error",safe(ex.getMessage(),"Invalid request")));}
 @ExceptionHandler(IllegalStateException.class) public ResponseEntity<Map<String,String>> unauthorized(IllegalStateException ex){return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error",safe(ex.getMessage(),"Authentication required")));}
 private String safe(String s,String fallback){return s==null||s.isBlank()?fallback:s;}
}
