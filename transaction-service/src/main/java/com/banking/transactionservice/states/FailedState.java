package com.banking.transactionservice.states;

import com.banking.transactionservice.entity.TransactionStatus;

public final class FailedState implements TransactionState {

    static final FailedState INSTANCE = new FailedState();

    private FailedState() {
    }

    @Override
    public TransactionStatus status() {
        return TransactionStatus.FAILED;
    }

    @Override
    public boolean canTransitionTo(TransactionStatus nextStatus) {
        return false;
    }
}
