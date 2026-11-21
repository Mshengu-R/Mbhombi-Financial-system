package com.banking.transactionservice.states;

import com.banking.transactionservice.entity.TransactionStatus;

public final class PendingState implements TransactionState {

    static final PendingState INSTANCE = new PendingState();

    private PendingState() {
    }

    @Override
    public TransactionStatus status() {
        return TransactionStatus.PENDING;
    }

    @Override
    public boolean canTransitionTo(TransactionStatus nextStatus) {
        return nextStatus == TransactionStatus.PROCCESSING
            || nextStatus == TransactionStatus.FAILED;
    }
}
