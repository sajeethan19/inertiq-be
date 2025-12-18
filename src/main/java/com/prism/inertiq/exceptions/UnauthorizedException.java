package com.prism.inertiq.exceptions;

import lombok.Getter;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/18/2025 11:34 PM
 **/
@Getter
public class UnauthorizedException extends RuntimeException{
    private final long code;
    public UnauthorizedException(String message, long code){
        super(message);
        this.code = code;
    }
}
