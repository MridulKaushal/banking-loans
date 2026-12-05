package com.mkdev.loans.exception;


public class LoanAlreadyPresentException extends RuntimeException{

    public LoanAlreadyPresentException(String message){
        super(message);
    }
}
