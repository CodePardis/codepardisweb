package ir.codepardis.codepardis.user;

import ir.codepardis.codepardis.global.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void delete(Long id, UserDeleteType userDeleteType){
        var user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("کاربری با این آیدی پیدا نشد !"));
        if (user.getStatus() == UserStatus.deleted){
            throw new NotFoundException("کاربری با این آیدی پیدا نشد !");
        }
        if (userDeleteType == UserDeleteType.hard) {
            userRepository.delete(user);
        } else if (userDeleteType == UserDeleteType.soft) {
            user.setStatus(UserStatus.deleted);
            userRepository.save(user);
        }else {
            throw new IllegalArgumentException("نوع حذف نامعتبر است !");
        }
    }

    public List<GetUserResponseDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> new GetUserResponseDTO(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getPhoneNumber(),
                        user.getStatus(),
                        user.isEmailVerified(),
                        user.isPhoneNumberVerified(),
                        new UserRoleResponseDTO(
                                user.getRole().getId(),
                                user.getRole().getName(),
                                user.getRole().getDescription()
                        )
                ))
                .toList();
    }


}
