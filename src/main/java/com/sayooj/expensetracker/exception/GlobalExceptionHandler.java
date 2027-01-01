package com.sayooj.expensetracker.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> invalidExceptionHandler(MethodArgumentNotValidException ex){
        Map<String,String> map=new HashMap<>();
        for(FieldError error:ex.getBindingResult().getFieldErrors()){
            map.put(error.getField(),error.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(map);

    }
    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<Map<String,String>> expenseNotFoundHandler(ExpenseNotFoundException ex){
        Map<String,String> map=new HashMap<>();
        map.put("error",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }
}
