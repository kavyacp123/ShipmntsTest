package com.demo.shipmnts.exception;

public class EmailAlreadyExists extends RuntimeException{
    public EmailAlreadyExists(String mess){
        super(mess);
    }
}
