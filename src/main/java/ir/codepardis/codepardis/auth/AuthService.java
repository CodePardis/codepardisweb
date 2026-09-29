package ir.codepardis.codepardis.auth;

import ir.codepardis.codepardis.common.util.PhoneNumberUtils;
import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.global.exception.AuthenticationException;
import ir.codepardis.codepardis.role.RoleService;
import ir.codepardis.codepardis.user.UserEntity;
import ir.codepardis.codepardis.user.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, RoleService roleService, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public void register(RegisterRequestDTO request) {
        var phoneNumber = PhoneNumberUtils.normalize(request.phoneNumber());
        var password = passwordEncoder.encode(request.password());

        if (userRepository.existsByEmail(request.email())) {
            throw new AlreadyExistsException("ایمیل شما از قبل ثبت شده !");
        }

        if (userRepository.existsByPhoneNumber(phoneNumber)) {
            throw new AlreadyExistsException("شماره تلفن شما از قبل ثبت شده !");
        }

        var user = UserEntity.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(phoneNumber)
                .password(password)
                .role(roleService.getDefaultUserRole())
                .build();

        userRepository.save(user);
    }

    public void login(LoginRequestDTO request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.identifier(),
                            request.password()
                    )
            );
        } catch (AuthenticationException e) {
            throw new AuthenticationException(
                    "ایمیل، شماره تلفن و یا رمز عبور شما اشتباه است !"
            );
        }
    }
}

