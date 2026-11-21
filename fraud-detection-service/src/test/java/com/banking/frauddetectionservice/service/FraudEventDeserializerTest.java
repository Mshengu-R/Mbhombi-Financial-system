package com.banking.frauddetectionservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.common.header.internals.RecordHeaders;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

class FraudEventDeserializerTest {

    @Test
    void deserializesTransactionEventsWithoutLoadingProducerEventClass() {
        JsonDeserializer<HashMap> jsonDeserializer = new JsonDeserializer<>(HashMap.class);
        ErrorHandlingDeserializer<HashMap> deserializer = new ErrorHandlingDeserializer<>(jsonDeserializer);
        deserializer.configure(Map.of(
            JsonDeserializer.USE_TYPE_INFO_HEADERS, false,
            JsonDeserializer.TRUSTED_PACKAGES, "*"
        ), false);

        RecordHeaders headers = new RecordHeaders();
        headers.add(new RecordHeader(
            "__TypeId__",
            "com.banking.transactionservice.TransactionInitiatedEvent".getBytes(StandardCharsets.UTF_8)
        ));
        byte[] json = """
            {"transactionId":"txn-123","amount":42.50}
            """.getBytes(StandardCharsets.UTF_8);

        Map event = deserializer.deserialize("transaction.initiated", headers, json);

        assertEquals("txn-123", event.get("transactionId"));
        assertEquals(42.50, ((Number) event.get("amount")).doubleValue());
    }
}
