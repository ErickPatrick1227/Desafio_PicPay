package com.PicPay_Desafio.service;

import com.PicPay_Desafio.client.AuthorizationClient;
import com.PicPay_Desafio.client.dto.TransferDTO;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService {
    private final AuthorizationClient authorizationClient;

    public AuthorizationService(AuthorizationClient authorizationClient) {
        this.authorizationClient = authorizationClient;
    }

    public boolean isAuthorized(TransferDTO transfer) {
       var resp = authorizationClient.isAuthorized();

       if (resp.getStatusCode().isError()) {
          throw new RuntimeException("Authorization service is unavailable");
       }
       return resp.getBody().authorized();

    }
}
