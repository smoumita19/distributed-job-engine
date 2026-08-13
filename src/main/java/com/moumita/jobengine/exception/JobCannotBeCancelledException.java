package com.moumita.jobengine.exception;

public class JobCannotBeCancelledException extends RuntimeException{

    public JobCannotBeCancelledException(String message) {
        super(message);
    }
}
