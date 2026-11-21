package com.banking.accountservice.service;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AccountEventConsumer {

    private final AccountService accountService;
    
    // Constructor injection for AccountService
    // initializing the accountService variable with the provided AccountService instance
    public AccountEventConsumer(AccountService accountService) {
        this.accountService = accountService;
    }

    // CREDITING THE RECIVER
    @KafkaListener(topics = {"transaction.completed", "community.transaction.completed"})
    public void consumeTransactionCompleted(
        @Payload Map<String, Object> payload) {

        try {
            String receiverAccountNumber = (String) payload.get("receiverAccountNumber");
            if (receiverAccountNumber == null) {
                receiverAccountNumber = (String) payload.get("recieverAccountNumber");
            }
            if (receiverAccountNumber == null || receiverAccountNumber.isBlank()) {
                throw new IllegalArgumentException(
                    "Completed transaction event is missing receiverAccountNumber."
                );
            }
            Object amountValue = payload.get("amount");
            if (amountValue == null) {
                throw new IllegalArgumentException("Completed transaction event is missing amount.");
            }
            BigDecimal amount = new BigDecimal(amountValue.toString());

            log.info("Crediting account: {} amount: {}", receiverAccountNumber, amount);
            accountService.creditBalance(receiverAccountNumber, amount);
        } catch (RuntimeException e) {
            log.error("Error crediting completed transaction", e);
            throw e;
        }
    }

    // Consume fraud
    @KafkaListener(topics = "fraud.detected")
    public void consumerFraudDetected(
        @Payload Map<String, Object> payload
    ){
        try {
            String accountNumber = (String) payload.get("accountNumber");
            log.warn("Fraud detected - blocking account: {}", accountNumber);
            accountService.blockAccount(accountNumber);
        } catch (Exception e) {
            log.error("Error handling fraud detected event", e);
        }
    }
}