package com.banking.frauddetectionservice.config;

import java.time.Instant;
import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import feign.RequestInterceptor;

@Configuration
public class FeignJwtConfig {

    private static final long SERVICE_TOKEN_TTL_SECONDS = 60;

    @Bean
    JwtEncoder fraudServiceJwtEncoder(
            @Value("${security.jwt.secret}") String base64Secret
    ) {
        if (base64Secret == null || base64Secret.isBlank()) {
            throw new IllegalArgumentException("security.jwt.secret must not be blank");
        }

        byte[] decodedSecret;
        try {
            decodedSecret = Base64.getDecoder().decode(base64Secret);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("security.jwt.secret must be valid Base64", exception);
        }

        if (decodedSecret.length < 32) {
            throw new IllegalArgumentException(
                    "security.jwt.secret must contain at least 32 decoded bytes");
        }

        SecretKey signingKey = new SecretKeySpec(decodedSecret, "HmacSHA256");
        return new NimbusJwtEncoder(new ImmutableSecret<>(signingKey));
    }

    @Bean
    RequestInterceptor requestInterceptor(JwtEncoder fraudServiceJwtEncoder) {
        return requestTemplate -> {
            Instant issuedAt = Instant.now();
            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .issuer("http://localhost/services/fraud-detection")
                    .subject("fraud-detection-service")
                    .issuedAt(issuedAt)
                    .expiresAt(issuedAt.plusSeconds(SERVICE_TOKEN_TTL_SECONDS))
                    .build();
            JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
            String token = fraudServiceJwtEncoder
                    .encode(JwtEncoderParameters.from(header, claims))
                    .getTokenValue();

            requestTemplate.header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
        };
    }
}