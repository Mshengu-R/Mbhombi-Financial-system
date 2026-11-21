package com.banking.transactionservice.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "community-account-service", url = "http://localhost:8086")
@EnableFeignClients
public interface CommunityAccountServiceClient {

    @PutMapping("/api/v1/community-accounts/{accountNumber}/deduct")
    String deductBalance(
            @PathVariable("accountNumber") String accountNumber,
            @RequestParam BigDecimal amount);

    @PutMapping("/api/v1/community-accounts/{accountNumber}/claim")
    String claimFunds(
            @PathVariable("accountNumber") String accountNumber,
            @RequestParam BigDecimal amount);

    @GetMapping("/api/v1/community-accounts/{accountNumber}/balance")
    BigDecimal getBalance(@PathVariable("accountNumber") String accountNumber);

}
