package ir.codepardis.codepardis.security;

import ir.codepardis.codepardis.common.util.PhoneNumberUtils;
import ir.codepardis.codepardis.user.UserEntity;
import ir.codepardis.codepardis.user.UserRepository;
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

        UserEntity user = userRepository.findByPhoneNumber(normalizedIdentifier)
                .or(() -> userRepository.findByEmail(normalizedIdentifier))
                .orElseThrow(
                        () -> new UsernameNotFoundException("User not found")
                );

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().getName())
                .build();
    }
}

