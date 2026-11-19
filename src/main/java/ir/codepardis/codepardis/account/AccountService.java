package ir.codepardis.codepardis.account;

import ir.codepardis.codepardis.global.exception.NotFoundException;
import ir.codepardis.codepardis.user.UserEntity;
import ir.codepardis.codepardis.user.UserRepository;
import ir.codepardis.codepardis.user.UserStatus;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AccountService {
    private final UserRepository userRepository;

    public AccountService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public void deleteAccount(Long id) {

        UserEntity user = userRepository.findById(id)
                .filter(u -> u.getStatus() != UserStatus.deleted)
                .orElseThrow(() ->
                        new NotFoundException("کاربری با این آیدی وجود ندارد !")
                );

        user.setStatus(UserStatus.deleted);
        user.setDeletedAt(LocalDateTime.now());

        userRepository.save(user);
    }
}
