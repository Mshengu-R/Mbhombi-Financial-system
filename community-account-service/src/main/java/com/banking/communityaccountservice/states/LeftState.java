package com.banking.communityaccountservice.states;

import com.banking.communityaccountservice.entity.CommunityMembershipStatus;

public final class LeftState implements CommunityMembershipState {

    static final LeftState INSTANCE = new LeftState();

    private LeftState() {
    }

    @Override
    public CommunityMembershipStatus status() {
        return CommunityMembershipStatus.LEFT;
    }

    @Override
    public boolean canJoin() {
        return true;
    }

    @Override
    public boolean canLeave() {
        return false;
    }

    @Override
    public boolean isActive() {
        return false;
    }

    @Override
    public CommunityMembershipState join() {
        return JoinedState.INSTANCE;
    }

    @Override
    public CommunityMembershipState leave() {
        throw new IllegalStateException("Only a joined member can leave.");
    }
}
