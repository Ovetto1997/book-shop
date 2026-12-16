package com.luca.bookshop.exception;

public class InvalidFileException extends RuntimeException {
    public InvalidFileException(String message){
        super(message);
    }
}
