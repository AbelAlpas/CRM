package com.example.CRM.security.policy;

import org.springframework.security.core.Authentication;

/** Shared role checks for commercial use cases and their web presentation. */
public final class CommercialAccessPolicy {
    private CommercialAccessPolicy() {}

    public static boolean isSales(Authentication authentication) {
        return hasRole(authentication, "ROLE_SALES");
    }

    public static boolean canManage(Authentication authentication) {
        return hasRole(authentication, "ROLE_ADMIN") || hasRole(authentication, "ROLE_MANAGER");
    }

    public static boolean isAssignedTo(String email, Authentication authentication) {
        return email != null && email.equalsIgnoreCase(authentication.getName());
    }

    private static boolean hasRole(Authentication authentication, String role) {
        return authentication.getAuthorities().stream()
            .anyMatch(authority -> role.equals(authority.getAuthority()));
    }
}
