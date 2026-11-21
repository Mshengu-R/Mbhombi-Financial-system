package com.banking.transactionservice.states;

import java.util.Objects;

import com.banking.transactionservice.entity.TransactionStatus;

public interface TransactionState {

    TransactionStatus status();

    boolean canTransitionTo(TransactionStatus nextStatus);

    static TransactionState from(TransactionStatus status) {
        return switch (Objects.requireNonNull(status, "Transaction status must be set.")) {
            case PENDING -> PendingState.INSTANCE;
            case PROCCESSING -> ProcessingState.INSTANCE;
            case PENDING_VERIFICATION -> PendingVerificationState.INSTANCE;
            case COMPLETED -> CompletedState.INSTANCE;
            case FAILED -> FailedState.INSTANCE;
            case FLAGGED -> FlaggedState.INSTANCE;
        };
    }
}
