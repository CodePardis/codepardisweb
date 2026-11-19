package ir.codepardis.codepardis.security;

import ir.codepardis.codepardis.common.util.PhoneNumberUtils;
import ir.codepardis.codepardis.role.RoleEntity;
import ir.codepardis.codepardis.user.UserEntity;
import ir.codepardis.codepardis.user.UserRepository;
import ir.codepardis.codepardis.user.UserStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String identifier) {

        final String normalizedIdentifier =
                PhoneNumberUtils.isPhoneNumber(identifier)
                        ? PhoneNumberUtils.normalize(identifier)
                        : identifier;

        UserEntity user = userRepository.findByPhoneNumber(normalizedIdentifier)
                .or(() -> userRepository.findByEmail(normalizedIdentifier))
                .orElseThrow(
                        () -> new UsernameNotFoundException("User not found")
                );

        if (user.getStatus() != UserStatus.active && user.getStatus() != UserStatus.pending) {
            throw new UsernameNotFoundException("User not found");
        }
        Set<GrantedAuthority> authorities = new HashSet<>();

        authorities.add(
                new SimpleGrantedAuthority(
                        "ROLE_" + user.getRole().getName()
                )
        );

        user.getRole().getPermissions().forEach(permission -> {

            authorities.add(
                    new SimpleGrantedAuthority(permission.getName())
            );

        });

        return org.springframework.security.core.userdetails.User
                .withUsername(normalizedIdentifier)
                .password(user.getPassword())
                .authorities(authorities)
                .disabled(
                        user.getStatus() != UserStatus.active
                                && user.getStatus() != UserStatus.pending
                )
                .build();
    }
}

