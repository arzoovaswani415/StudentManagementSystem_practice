package com.studentManagement.studentManagement.Exceptions;

public class InvalidEmailException extends Exception{
    public InvalidEmailException(){
        super("email is invalid");
    }
}
