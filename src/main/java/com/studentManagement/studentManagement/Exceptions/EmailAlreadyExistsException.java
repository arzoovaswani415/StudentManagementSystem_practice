package com.studentManagement.studentManagement.Exceptions;

public class EmailAlreadyExistsException extends Exception {
    public EmailAlreadyExistsException(){
        super("email already exists");
    }
}
