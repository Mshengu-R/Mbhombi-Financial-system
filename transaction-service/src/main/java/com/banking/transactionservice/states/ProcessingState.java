package com.banking.transactionservice.states;

import com.banking.transactionservice.entity.TransactionStatus;

public final class ProcessingState implements TransactionState {

    static final ProcessingState INSTANCE = new ProcessingState();

    private ProcessingState() {
    }

    @Override
    public TransactionStatus status() {
        return TransactionStatus.PROCCESSING;
    }

    @Override
    public boolean canTransitionTo(TransactionStatus nextStatus) {
        return nextStatus == TransactionStatus.PENDING_VERIFICATION
            || nextStatus == TransactionStatus.COMPLETED
            || nextStatus == TransactionStatus.FAILED
            || nextStatus == TransactionStatus.FLAGGED;
    }
}
