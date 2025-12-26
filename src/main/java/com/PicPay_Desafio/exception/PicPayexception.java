package com.PicPay_Desafio.exception;

import org.springframework.http.ProblemDetail;

public class PicPayexception extends RuntimeException{
    public ProblemDetail toProblemDetail () {
        var pb = ProblemDetail.forStatus(500);
        pb.setTitle("PicPay Internal Error");
        return pb;
    }
}
