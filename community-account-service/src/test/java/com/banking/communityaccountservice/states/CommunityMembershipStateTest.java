package com.banking.communityaccountservice.states;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.banking.communityaccountservice.entity.CommunityMembership;
import com.banking.communityaccountservice.entity.CommunityMembershipStatus;

class CommunityMembershipStateTest {

    @Test
    void joinedMembershipCanLeaveAndLeftMembershipCanRejoin() {
        CommunityMembership membership = membershipWithStatus(CommunityMembershipStatus.JOINED);

        assertTrue(membership.isActive());
        assertTrue(membership.canLeave());
        assertFalse(membership.canJoin());

        membership.leave();
        assertEquals(CommunityMembershipStatus.LEFT, membership.getStatus());
        assertFalse(membership.isActive());
        assertTrue(membership.canJoin());
        assertFalse(membership.canLeave());

        membership.join();
        assertEquals(CommunityMembershipStatus.JOINED, membership.getStatus());
    }

    @Test
    void blockedMembershipCanRejoinAsBefore() {
        CommunityMembership membership = membershipWithStatus(CommunityMembershipStatus.BLOCKED);

        assertFalse(membership.isActive());
        assertTrue(membership.canJoin());
        membership.join();

        assertEquals(CommunityMembershipStatus.JOINED, membership.getStatus());
    }

    @Test
    void invalidTransitionsAreRejected() {
        CommunityMembership joined = membershipWithStatus(CommunityMembershipStatus.JOINED);
        assertThrows(IllegalStateException.class, joined::join);

        CommunityMembership left = membershipWithStatus(CommunityMembershipStatus.LEFT);
        assertThrows(IllegalStateException.class, left::leave);
    }

    @Test
    void transitionsRequireAnInitialStatus() {
        CommunityMembership membership = new CommunityMembership();
        assertThrows(IllegalStateException.class, membership::canJoin);
    }

    private CommunityMembership membershipWithStatus(CommunityMembershipStatus status) {
        CommunityMembership membership = new CommunityMembership();
        membership.setStatus(status);
        return membership;
    }
}
