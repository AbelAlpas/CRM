package com.example.CRM;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.CRM.security.policy.CommercialAccessPolicy;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

class CommercialAccessPolicyTests {
    @Test
    void adminAndManagerCanManageButSalesCannot() {
        assertTrue(CommercialAccessPolicy.canManage(auth("ROLE_ADMIN")));
        assertTrue(CommercialAccessPolicy.canManage(auth("ROLE_MANAGER")));
        assertFalse(CommercialAccessPolicy.canManage(auth("ROLE_SALES")));
        assertTrue(CommercialAccessPolicy.isSales(auth("ROLE_SALES")));
        assertFalse(CommercialAccessPolicy.isSales(auth("ROLE_MANAGER")));
    }

    @Test
    void ownershipUsesAuthenticatedEmailIgnoringCase() {
        var sales = auth("ROLE_SALES");
        assertTrue(CommercialAccessPolicy.isAssignedTo("SALES@EXAMPLE.COM", sales));
        assertFalse(CommercialAccessPolicy.isAssignedTo("other@example.com", sales));
        assertFalse(CommercialAccessPolicy.isAssignedTo(null, sales));
    }

    private UsernamePasswordAuthenticationToken auth(String role) {
        return new UsernamePasswordAuthenticationToken("sales@example.com", "unused",
            java.util.List.of(new SimpleGrantedAuthority(role)));
    }
}
