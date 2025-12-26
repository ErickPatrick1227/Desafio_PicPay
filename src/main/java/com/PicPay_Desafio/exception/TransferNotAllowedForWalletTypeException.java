package com.PicPay_Desafio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

public class TransferNotAllowedForWalletTypeException extends PicPayexception {
    @Override
    public ProblemDetail toProblemDetail() {
        var pb = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);
        pb.setTitle("Transfer Not Allowed");
        pb.setDetail("Transfers are not allowed for the wallet type of the payer.");
        return pb;
    }
}
