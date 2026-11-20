package ir.codepardis.codepardis.auth;

import ir.codepardis.codepardis.common.util.PhoneNumberUtils;
import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.role.RoleService;
import ir.codepardis.codepardis.user.UserEntity;
import ir.codepardis.codepardis.user.UserRepository;
import ir.codepardis.codepardis.user.UserStatus;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;
    private final SessionAuthenticationStrategy sessionAuthenticationStrategy;

    public AuthService(UserRepository userRepository,
                       RoleService roleService,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       SecurityContextRepository securityContextRepository,
                       SessionAuthenticationStrategy sessionAuthenticationStrategy) {
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
        this.sessionAuthenticationStrategy = sessionAuthenticationStrategy;
    }

    @Transactional
    public void register(RegisterRequestDTO request) {

        var phoneNumber = PhoneNumberUtils.normalize(request.phoneNumber());

        var emailUser = userRepository.findByEmail(request.email());
        var phoneUser = userRepository.findByPhoneNumber(phoneNumber);

        if (emailUser.isPresent() && phoneUser.isPresent()
                && !emailUser.get().getId().equals(phoneUser.get().getId())) {
            throw new AlreadyExistsException("ایمیل و شماره تلفن متعلق به حساب‌های متفاوت هستند");
        }

        var existingUser = emailUser.or(() -> phoneUser);

        if (existingUser.isPresent()) {

            var user = existingUser.get();

            if (user.getStatus() != UserStatus.deleted) {
                throw new AlreadyExistsException("این حساب قبلاً ثبت‌نام کرده است");
            }

            user.setFirstName(request.firstName());
            user.setLastName(request.lastName());
            user.setPassword(passwordEncoder.encode(request.password()));
            user.setStatus(UserStatus.pending);

            userRepository.save(user);
            return;
        }

        var newUser = UserEntity.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(phoneNumber)
                .password(passwordEncoder.encode(request.password()))
                .role(roleService.getDefaultUserRole())
                .build();

        userRepository.save(newUser);
    }


    public void login(
            LoginRequestDTO request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse
    ) {

        Authentication authentication;

        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.identifier(),
                            request.password()
                    )
            );

        } catch (org.springframework.security.core.AuthenticationException e) {
            throw new ir.codepardis.codepardis.global.exception.AuthenticationException(
                    "ایمیل، شماره تلفن و یا رمز عبور شما اشتباه است !"
            );
        }
        sessionAuthenticationStrategy.onAuthentication(
                authentication,
                httpRequest,
                httpResponse
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();

        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        securityContextRepository.saveContext(
                context,
                httpRequest,
                httpResponse
        );
    }

}

