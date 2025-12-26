package com.PicPay_Desafio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class PicPayexception extends RuntimeException{
    public ProblemDetail toProblemDetail () {
        var pb = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        pb.setTitle("PicPay Internal Error");
        return pb;
    }
}
