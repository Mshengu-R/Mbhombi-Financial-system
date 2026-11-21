package com.banking.communityaccountservice.states;

import com.banking.communityaccountservice.entity.CommunityMembershipStatus;

public final class JoinedState implements CommunityMembershipState {

    static final JoinedState INSTANCE = new JoinedState();

    private JoinedState() {
    }

    @Override
    public CommunityMembershipStatus status() {
        return CommunityMembershipStatus.JOINED;
    }

    @Override
    public boolean canJoin() {
        return false;
    }

    @Override
    public boolean canLeave() {
        return true;
    }

    @Override
    public boolean isActive() {
        return true;
    }

    @Override
    public CommunityMembershipState join() {
        throw new IllegalStateException("A joined member cannot join again.");
    }

    @Override
    public CommunityMembershipState leave() {
        return LeftState.INSTANCE;
    }
}
