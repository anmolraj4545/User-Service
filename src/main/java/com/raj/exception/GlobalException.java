package com.raj.exception;

import com.raj.payload.response.ExceptionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalException
{
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> ExceptionHandler(Exception exception, WebRequest webRequest)
    {
        ExceptionResponse response=new ExceptionResponse(

                exception.getMessage(),
                webRequest.getDescription(false),
                LocalDateTime.now()

        );
        return ResponseEntity.ok(response);

    }

}
