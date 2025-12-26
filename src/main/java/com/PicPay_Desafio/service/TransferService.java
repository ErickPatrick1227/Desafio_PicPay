package com.PicPay_Desafio.service;

import com.PicPay_Desafio.client.dto.TransferDTO;
import com.PicPay_Desafio.entity.Transfer;
import com.PicPay_Desafio.entity.Wallet;
import com.PicPay_Desafio.exception.InsufficientBalanceException;
import com.PicPay_Desafio.exception.TranferNotAuthorizedException;
import com.PicPay_Desafio.exception.TransferNotAllowedForWalletTypeException;
import com.PicPay_Desafio.exception.WalletNotFoundException;
import com.PicPay_Desafio.repository.TransferRepository;
import com.PicPay_Desafio.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class TransferService {
    private final NotificationService notificationService;
    private final AuthorizationService authorizationService;
    private final TransferRepository transferRepository;
    private final WalletRepository walletRepository;

    public TransferService(NotificationService notificationService, AuthorizationService authorizationService, TransferRepository transferRepository, WalletRepository walletRepository) {
        this.notificationService = notificationService;
        this.authorizationService = authorizationService;
        this.transferRepository = transferRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional
    public Transfer transfer(TransferDTO transferDTO) {

        var sender = walletRepository.findById(transferDTO.payer())
                .orElseThrow(() -> new WalletNotFoundException(transferDTO.payer()));

        var receiver = walletRepository.findById(transferDTO.payee())
                .orElseThrow(() -> new WalletNotFoundException(transferDTO.payee()));

        validateTransfer(transferDTO, sender);

        sender.debit(transferDTO.value());
        receiver.credit(transferDTO.value());

        var transfer = new Transfer(sender, receiver, transferDTO.value());


        walletRepository.save(sender);
        walletRepository.save(receiver);
        var transferResult = transferRepository.save(transfer);

        CompletableFuture.runAsync(() -> notificationService.sendNotification(transferResult));
        return transferResult;
    }

    private void validateTransfer(TransferDTO transferDTO, Wallet sender) {
        if (!sender.isTransferAllowedForWalletType()) {
            throw new TransferNotAllowedForWalletTypeException();
        }
        if (!sender.isBalanceGreaterThanOrEqualTo(transferDTO.value())) {
            throw new InsufficientBalanceException();
        }
        if (!authorizationService.isAuthorized(transferDTO)) {
            throw new TranferNotAuthorizedException();
        }
    }
}
