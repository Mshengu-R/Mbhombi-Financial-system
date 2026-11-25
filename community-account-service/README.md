# Community Account Service

This service provides community-based banking features for the Mbhombi Financial Services platform.

## Features
- Create community accounts
- Choose account type (STOKVEL or OTHER)
- Create communities with a creator-supplied 6-digit join code
- Join and leave communities
- Store community rules and payout description
- Transfer funds into the community account using the generated account number
- Allow members to claim funds from the shared pool when they are eligible
- Notify other active members through the existing Kafka notification configuration when funds are claimed
- Allow the creator to update the community description and rules

## Main API flow

1. Create an account with `POST /api/v1/community-accounts/community/create`.
	The authenticated JWT supplies the creator customer ID. The request must contain a six-digit `joinCode`.
2. Search an account with `GET /api/v1/community-accounts/{accountNumber}`.
3. Join with `POST /api/v1/community-accounts/{accountNumber}/{joinCode}/join`. The authenticated JWT supplies the customer ID; the role is always `MEMBER` and status is `JOINED`.
4. Leave with `POST /api/v1/community-accounts/{accountNumber}/leave`. The authenticated JWT supplies the customer ID.
5. Claim funds with `PUT /api/v1/community-accounts/{accountNumber}/claim?amount={amount}`. The authenticated JWT supplies the claimant customer ID.
	The response contains the claimed amount and remaining balance; other active members receive a Kafka notification.

## Run with Maven
Use Command Prompt:

```cmd
cd C:\Users\Dell\OneDrive\Documentos\Mbhombi-Financial-Services\Mbhombi-Financial-System\community-account-service
mvnw.cmd spring-boot:run
```

## Build
```cmd
mvnw.cmd clean package
```

## Docker
```cmd
docker build -t community-account-service .
docker run -p 8087:8087 community-account-service
```
