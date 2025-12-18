package com.prism.inertiq.exceptions;

import com.prism.inertiq.dto.responses.GeneralAPIRes;
import org.springframework.http.HttpMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Gulendran Sajeethan
 * @org Smartzi
 * @since 12/12/2025 10:58 PM
 **/
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<GeneralAPIRes> handleNotFoundException(NotFoundException ex){
        GeneralAPIRes resp = new GeneralAPIRes(ex.getMessage(), false, null, ex.getCode());
        return new ResponseEntity<>(resp, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<GeneralAPIRes> handleBadRequestException(BadRequestException ex){
        GeneralAPIRes resp = new GeneralAPIRes(ex.getMessage(), false, null, ex.getCode());
        return new ResponseEntity<>(resp, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<GeneralAPIRes> handleUnauthorizedException(UnauthorizedException ex){
        GeneralAPIRes resp = new GeneralAPIRes(ex.getMessage(), false, null, ex.getCode());
        return new ResponseEntity<>(resp, HttpStatus.UNAUTHORIZED);
    }
}
