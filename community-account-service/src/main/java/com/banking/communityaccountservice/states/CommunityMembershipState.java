package com.banking.communityaccountservice.states;

import java.util.Objects;

import com.banking.communityaccountservice.entity.CommunityMembershipStatus;

public interface CommunityMembershipState {

    CommunityMembershipStatus status();

    boolean canJoin();

    boolean canLeave();

    boolean isActive();

    CommunityMembershipState join();

    CommunityMembershipState leave();

    static CommunityMembershipState from(CommunityMembershipStatus status) {
        return switch (Objects.requireNonNull(status, "Community membership status must be set.")) {
            case JOINED -> JoinedState.INSTANCE;
            case LEFT -> LeftState.INSTANCE;
            case BLOCKED -> BlockedState.INSTANCE;
        };
    }
}
