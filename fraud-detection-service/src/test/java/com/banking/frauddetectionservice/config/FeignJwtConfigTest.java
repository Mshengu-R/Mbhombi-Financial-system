package com.banking.frauddetectionservice.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.spec.SecretKeySpec;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.http.HttpHeaders;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import feign.RequestTemplate;

class FeignJwtConfigTest {

    @Test
    void createsJwtEncoderFromConfiguredSecret() {
        String base64Secret = Base64.getEncoder().encodeToString(
                "0123456789abcdef0123456789abcdef".getBytes(StandardCharsets.UTF_8));

        new ApplicationContextRunner()
                .withInitializer(new ConfigDataApplicationContextInitializer())
                .withUserConfiguration(FeignJwtConfig.class)
                .withPropertyValues("JWT_SECRET=" + base64Secret)
                .run(context -> assertNotNull(context.getBean(JwtEncoder.class)));
    }

    @Test
    void addsServiceJwtAcceptedByDownstreamJwtDecoder() {
        byte[] testSecret = "0123456789abcdef0123456789abcdef"
                .getBytes(StandardCharsets.UTF_8);
        String base64Secret = Base64.getEncoder().encodeToString(testSecret);
        FeignJwtConfig config = new FeignJwtConfig();
        JwtEncoder encoder = config.fraudServiceJwtEncoder(base64Secret);
        RequestTemplate request = new RequestTemplate();

        config.requestInterceptor(encoder).apply(request);

        String authorization = request.headers().get(HttpHeaders.AUTHORIZATION)
                .iterator().next();
        assertTrue(authorization.startsWith("Bearer "));

        JwtDecoder decoder = NimbusJwtDecoder
                .withSecretKey(new SecretKeySpec(testSecret, "HmacSHA256"))
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
        Jwt token = decoder.decode(authorization.substring("Bearer ".length()));

        assertNotNull(token.getExpiresAt());
        assertEquals("fraud-detection-service", token.getSubject());
        assertEquals("https://mbhombi.local/services/fraud-detection", token.getIssuer().toString());
    }
}
