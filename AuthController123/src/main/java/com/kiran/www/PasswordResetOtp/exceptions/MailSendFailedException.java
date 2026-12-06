package com.kiran.www.PasswordResetOtp.exceptions;

public class MailSendFailedException extends RuntimeException{
    public MailSendFailedException(String message){
        super(message);

    }
}
