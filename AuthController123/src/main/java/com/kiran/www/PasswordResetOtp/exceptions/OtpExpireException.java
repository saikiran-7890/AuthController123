package com.kiran.www.PasswordResetOtp.exceptions;

public class OtpExpireException extends RuntimeException {
    public OtpExpireException (String message){
        super(message);

    }
}
