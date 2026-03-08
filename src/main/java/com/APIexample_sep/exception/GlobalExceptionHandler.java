package com.APIexample_sep.exception;

import com.APIexample_sep.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> globalExceptionHandler(
            Exception e,
            WebRequest request // for url purpose
    ){
        ErrorDto dto = new ErrorDto(new Date(),e.getMessage(),request.getDescription(true));
        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }


    // Generate Custom Exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDto> resourceNotFoundExceptionHandler(
            ResourceNotFoundException e,
            WebRequest request // for url purpose
    ){
        ErrorDto dto = new ErrorDto(new Date(),e.getMessage(),request.getDescription(true));
        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
