package com.banking.transactionservice.states;

import com.banking.transactionservice.entity.TransactionStatus;

public final class FlaggedState implements TransactionState {

    static final FlaggedState INSTANCE = new FlaggedState();

    private FlaggedState() {
    }

    @Override
    public TransactionStatus status() {
        return TransactionStatus.FLAGGED;
    }

    @Override
    public boolean canTransitionTo(TransactionStatus nextStatus) {
        return false;
    }
}
