package com.banking.frauddetectionservice.client;

import java.math.BigDecimal;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.banking.frauddetectionservice.config.FeignJwtConfig;

@FeignClient (name = "account-service", configuration = FeignJwtConfig.class, url = "${account.service.url}")
public interface AccountServiceClient {
    
    @GetMapping("/api/v1/accounts/{accountNumber}/balance")
    BigDecimal getBalance (
        @PathVariable String accountNumber
    );
}
