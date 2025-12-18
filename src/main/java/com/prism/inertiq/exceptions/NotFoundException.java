package com.prism.inertiq.exceptions;

import lombok.Getter;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/18/2025 11:11 PM
 **/
@Getter
public class NotFoundException extends RuntimeException{
    private final long code;
    public NotFoundException(String message, long code){
        super(message);
        this.code = code;
    }
}
