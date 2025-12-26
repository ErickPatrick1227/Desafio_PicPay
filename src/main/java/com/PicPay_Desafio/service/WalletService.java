package com.PicPay_Desafio.service;

import com.PicPay_Desafio.controller.dto.CreateWalletDTO;
import com.PicPay_Desafio.entity.Wallet;
import com.PicPay_Desafio.exception.CustomerDataAlreadyExistsException;
import com.PicPay_Desafio.repository.WalletRepository;
import org.springframework.stereotype.Service;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Wallet createWallet(CreateWalletDTO dto) {

        var walletdb = walletRepository.findByCpfCnpjOrEmail(dto.cpfCnpj(), dto.email());
        if (walletdb.isPresent()) {
            throw new CustomerDataAlreadyExistsException("CPF/CNPJ or Email already registered");
        }

        return walletRepository.save(dto.toWallet());
    }
}