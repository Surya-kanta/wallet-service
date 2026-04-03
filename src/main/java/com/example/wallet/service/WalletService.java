package com.example.wallet.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

import com.example.wallet.dto.WalletRequest;
import com.example.wallet.entity.Wallet;
import com.example.wallet.repository.WalletRepository;

import jakarta.transaction.Transactional;

@Service
public class WalletService {

    @Autowired
    private WalletRepository repository;

    @Retryable(
    	    value = {OptimisticLockingFailureException.class},
    	    maxRetries = 5,
    	    delay = 50)
    @Transactional
    public void process(WalletRequest request) {

        Wallet wallet = repository.findById(request.getWalletId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        if ("DEPOSIT".equals(request.getOperationType())) {
            wallet.setBalance(wallet.getBalance().add(request.getAmount()));

        } else if ("WITHDRAW".equals(request.getOperationType())) {

            if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                throw new RuntimeException("Insufficient funds");
            }

            wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));
        }
    }

    public BigDecimal getBalance(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wallet not found"))
                .getBalance();
    }
    
    @Transactional
    public void createWallet(UUID id) {
        Wallet wallet = new Wallet();
        wallet.setId(id);
        wallet.setBalance(BigDecimal.ZERO);
        repository.save(wallet);
    }
}