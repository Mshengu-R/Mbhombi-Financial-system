package com.banking.transactionservice.service;

import org.springframework.stereotype.Component;

import com.banking.transactionservice.dto.TransactionResponse;
import com.banking.transactionservice.entity.Transaction;

@Component 
public class TransactionMapper {
    
public TransactionResponse mapToResponse(Transaction transaction) {
    
    TransactionResponse response = new TransactionResponse();

    response.setId(transaction.getId());
    response.setSenderAccountNumber(transaction.getSenderAccountNumber());
    response.setRecieverAccountNumber(transaction.getRecieverAccountNumber());
    response.setAmount(transaction.getAmount());
    response.setType(transaction.getType());
    response.setStatus(transaction.getStatus());
    response.setDescription(transaction.getDescription());
    response.setFailureReason(transaction.getFailureReason());
    response.setReferenceNumber(transaction.getReferenceNumber());
    response.setCreatedAt(transaction.getCreatedAt());
    response.setCompletedAt(transaction.getCompletedAt());
    return response;

}

}
