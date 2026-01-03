package com.studentManagement.studentManagement.Exceptions;

public class IdDoesNotExistsException extends Exception{
    public IdDoesNotExistsException(){
        super("id doesnt exists in db");
    }
}
