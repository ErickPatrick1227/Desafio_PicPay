package com.PicPay_Desafio.exception;

import org.springframework.http.ProblemDetail;

public class CusomerDataAlreadyExistsException extends PicPayexception {
private final String detail;

    public CusomerDataAlreadyExistsException(String detail) {
        this.detail = detail;
    }

    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(422);
        pb.setTitle("Customer data already exists");
        pb.setDetail(detail);

        return pb;
    }
}
