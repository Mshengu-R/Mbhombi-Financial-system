package com.banking.transactionservice.states;

import com.banking.transactionservice.entity.TransactionStatus;

public final class PendingVerificationState implements TransactionState {

    static final PendingVerificationState INSTANCE = new PendingVerificationState();

    private PendingVerificationState() {
    }

    @Override
    public TransactionStatus status() {
        return TransactionStatus.PENDING_VERIFICATION;
    }

    @Override
    public boolean canTransitionTo(TransactionStatus nextStatus) {
        return nextStatus == TransactionStatus.COMPLETED
            || nextStatus == TransactionStatus.FAILED
            || nextStatus == TransactionStatus.FLAGGED;
    }
}
