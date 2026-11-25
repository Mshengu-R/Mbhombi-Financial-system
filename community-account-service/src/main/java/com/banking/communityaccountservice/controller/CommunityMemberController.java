package com.banking.communityaccountservice.controller;

import org.springframework.web.bind.annotation.RestController;

import com.banking.communityaccountservice.dto.JoinCommunityRequest;
import com.banking.communityaccountservice.dto.JoinCommunityResponse;
import com.banking.communityaccountservice.security.JwtUtil;
import com.banking.communityaccountservice.service.CommunityMembershipService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/community-accounts")
@Slf4j
@RequiredArgsConstructor
public class CommunityMemberController {
    
        private final CommunityMembershipService communityMembershipService;
        private final JwtUtil jwtUtil;


        @PostMapping("/{accountNumber}/{joinCode}/join")
    public ResponseEntity<JoinCommunityResponse> joinCommunity(
            @PathVariable String accountNumber,
            @PathVariable String joinCode,
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody JoinCommunityRequest request) {
        String customerId = jwtUtil.customerId(jwt);
        return ResponseEntity.ok(communityMembershipService.joinCommunity(accountNumber, customerId, joinCode, request));
    }

    
    @PostMapping("/{accountNumber}/leave")
    public ResponseEntity<JoinCommunityResponse> leaveCommunity(
            @PathVariable String accountNumber,
            @AuthenticationPrincipal Jwt jwt) {
        String customerId = jwtUtil.customerId(jwt);
        return ResponseEntity.ok(communityMembershipService.leaveCommunity(accountNumber, customerId));
    }

    

}
