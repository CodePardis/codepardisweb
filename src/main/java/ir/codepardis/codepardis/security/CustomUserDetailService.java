package ir.codepardis.codepardis.security;

import ir.codepardis.codepardis.common.util.PhoneNumberUtils;
import ir.codepardis.codepardis.user.UserEntity;
import ir.codepardis.codepardis.user.UserRepository;
import ir.codepardis.codepardis.user.UserStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String identifier){
        final String normalizedIdentifier =
                PhoneNumberUtils.isPhoneNumber(identifier)
                        ? PhoneNumberUtils.normalize(identifier)
                        : identifier;
        
        System.out.println("Original identifier: " + identifier);
        System.out.println("Is phone: " + PhoneNumberUtils.isPhoneNumber(identifier));
        System.out.println("Normalized: " + normalizedIdentifier);

        UserEntity user = userRepository.findByPhoneNumber(normalizedIdentifier)
                .or(() -> userRepository.findByEmail(normalizedIdentifier))
                .orElseThrow(
                        () -> new UsernameNotFoundException("User not found")
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(normalizedIdentifier)
                .password(user.getPassword())
                .roles(user.getRole().getName())
                .disabled(user.getStatus() != UserStatus.active && user.getStatus() != UserStatus.pending)
                .build();
    }
}

