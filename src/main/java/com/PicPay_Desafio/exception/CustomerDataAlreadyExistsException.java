package com.PicPay_Desafio.exception;

import org.springframework.http.ProblemDetail;

public class CustomerDataAlreadyExistsException extends PicPayexception {
private final String detail;

    public CustomerDataAlreadyExistsException(String detail) {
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
