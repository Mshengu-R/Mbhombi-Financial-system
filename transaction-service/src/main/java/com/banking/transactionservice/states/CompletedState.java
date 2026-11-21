package com.banking.transactionservice.states;

import com.banking.transactionservice.entity.TransactionStatus;

public final class CompletedState implements TransactionState {

    static final CompletedState INSTANCE = new CompletedState();

    private CompletedState() {
    }

    @Override
    public TransactionStatus status() {
        return TransactionStatus.COMPLETED;
    }

    @Override
    public boolean canTransitionTo(TransactionStatus nextStatus) {
        return false;
    }
}
