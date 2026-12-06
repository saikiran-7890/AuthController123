package com.kiran.www.user.exceptions;

public class DuplicateRecordException extends RuntimeException{

    public DuplicateRecordException(String message){
        super(message);
    }
}
