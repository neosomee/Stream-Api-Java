package com.example.employyers.exceptions;


public class EmployeeException {

    public static class EmployeeNotFoundException extends RuntimeException {
        public EmployeeNotFoundException(String message) {
            super(message);
        }
    }

    public static class EmployeeStorageIsFullException extends RuntimeException {
        public EmployeeStorageIsFullException(String message) {
            super(message);
        }
    }

    public static class EmployeeAlreadyAddedException extends RuntimeException {
        public EmployeeAlreadyAddedException(String message) {
            super(message);
        }
    }
}
