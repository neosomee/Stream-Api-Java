package com.example.employyers.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionsSettings {

    @ExceptionHandler(EmployeeException.EmployeeNotFoundException.class)
    public ResponseEntity<String> handleEmployeeNotFound(EmployeeException.EmployeeNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EmployeeException.EmployeeStorageIsFullException.class)
    public ResponseEntity<String> handleEmployeeStorageIsFull(EmployeeException.EmployeeStorageIsFullException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmployeeException.EmployeeAlreadyAddedException.class)
    public ResponseEntity<String> handleEmployeeAlreadyAdded(EmployeeException.EmployeeAlreadyAddedException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    // Общий обработчик других исключений, если нужно
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllOthers(Exception ex) {
        return new ResponseEntity<>("Внутренняя ошибка сервера: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

