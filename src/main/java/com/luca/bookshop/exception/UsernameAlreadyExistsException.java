package com.luca.bookshop.exception;



public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException(String username) {
        super("Lo usename '" + username + " ' è già in uso");
    }
}
