package com.PicPay_Desafio.controller;

import com.PicPay_Desafio.exception.PicPayexception;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(PicPayexception.class)
    public ProblemDetail handlePicPayException(PicPayexception ex) {
        return ex.toProblemDetail();
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationException(MethodArgumentNotValidException ex) {
        var fieldError = ex.getFieldErrors()
                .stream()
                .map(f -> new invalidParam(f.getField(), f.getDefaultMessage()))
                .toList();

        var pb = ProblemDetail.forStatus(400);
        pb.setTitle("Invalid parameters");
        pb.setDetail("One or more parameters are invalid");
        pb.setProperty("invalid-params", fieldError);

        return pb;
    }

    private record invalidParam(String name, String reason){}
}
