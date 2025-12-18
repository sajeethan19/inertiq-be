package com.prism.inertiq.exceptions;

import lombok.Getter;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/18/2025 11:29 PM
 **/
@Getter
public class BadRequestException extends RuntimeException{
    private final long code;
    public BadRequestException(String message, long code){
        super(message);
        this.code = code;
    }
}
