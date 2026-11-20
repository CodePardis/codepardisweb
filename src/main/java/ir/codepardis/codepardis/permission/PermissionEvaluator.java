package ir.codepardis.codepardis.permission;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component("permission")
public class PermissionEvaluator {

    public boolean has(String permission) {

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated()) {
            return false;
        }

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_OWNER"))) {
            return true;
        }

        String[] parts = permission.split(":");

        if (parts.length != 2) {
            return false;
        }

        String resource = parts[0];

        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authority ->
                        authority.equals(permission) ||
                                authority.equals(resource + ":all")
                );
    }
}