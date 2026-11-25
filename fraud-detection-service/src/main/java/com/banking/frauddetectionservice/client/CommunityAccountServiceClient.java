package com.banking.frauddetectionservice.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.banking.frauddetectionservice.config.FeignJwtConfig;

@FeignClient(name = "community-account-service", configuration = FeignJwtConfig.class, url = "${community-account.service.url}")
public interface CommunityAccountServiceClient {

    @GetMapping("/api/v1/community-accounts/{accountNumber}/balance")
    BigDecimal getBalance(@PathVariable("accountNumber") String accountNumber);
}
