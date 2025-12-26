package com.PicPay_Desafio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class TranferNotAuthorizedException extends PicPayexception {

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.FORBIDDEN);
        pb.setTitle("Transfer Not Authorized");
        pb.setDetail("The transfer was not authorized by the authorization service.");
        return pb;
    }
}
