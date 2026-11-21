package com.banking.transactionservice.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;

import com.banking.transactionservice.states.TransactionState;

// import jakarta.persistence.Table;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JPA entity representing a financial transaction. Stored fields include sender/receiver,
 * amount, type, status and timestamps. Enum fields are persisted as their String names so
 * they are readable in the database.
 */
@Entity
@Table(name = "transactions")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String senderAccountNumber;
    
    @Column(nullable = false)
    private String recieverAccountNumber;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    // @Column(nullable = false)
    private String description;

    private String failureReason;

    private String referenceNumber;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime completedAt; // transaction completion

    public void setStatus(TransactionStatus nextStatus) {
        if (status == null) {
            status = Objects.requireNonNull(nextStatus, "Transaction status must be set.");
            return;
        }

        TransactionState currentState = TransactionState.from(status);
        TransactionState nextState = TransactionState.from(nextStatus);
        if (currentState.status() == nextState.status()) {
            return;
        }
        if (!currentState.canTransitionTo(nextState.status())) {
            throw new IllegalStateException(
                "Transaction cannot transition from " + status + " to " + nextStatus + "."
            );
        }
        status = nextState.status();
    }

}
