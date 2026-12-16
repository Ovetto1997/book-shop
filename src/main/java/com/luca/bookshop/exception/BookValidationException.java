package com.luca.bookshop.exception;

public class BookValidationException extends RuntimeException{
    public BookValidationException(String message) {
        super(message);
    }
}
