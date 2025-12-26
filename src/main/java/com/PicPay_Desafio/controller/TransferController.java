package com.PicPay_Desafio.controller;

import com.PicPay_Desafio.client.dto.TransferDTO;
import com.PicPay_Desafio.entity.Transfer;
import com.PicPay_Desafio.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransferController {
    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping("/transfers")
    public ResponseEntity<Transfer> transfer(@RequestBody @Valid TransferDTO transferDTO) {
     var resp =  transferService.transfer(transferDTO);

     return ResponseEntity.ok(resp);

    }

}
