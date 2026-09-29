package ir.codepardis.codepardis.userProfile;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDate;

public record UpdateProfileRequestDTO(
        Long userId,
        @Size(max = 256, message = "طول بیوگرافی شما بیش از حد مجاز است !")
        String bio,
        @Past(message = "سن شما کمتر از حد مجاز است !")
        LocalDate birthDate,
        Gender gender,
        @Size(max = 100, message = "طول نام شهر شما بیش از حد است !")
        String city,
        @Size(max = 100, message = "طول نام کشور شما بیش از حد است !")
        String country,
        @Size(max = 256, message = "طول لینک وبسایت شما بیش از حد مجاز است !")
        @URL(message = "لینک وبسایت نامعتبر !")
        String website,
        @Size(max = 256, message = "طول لینک گیتهاب شما بیش از حد مجاز است !")
        @URL(message = "لینک گیتهاب نامعتبر !")
        String githubUrl,
        @Size(max = 256, message = "طول لینک لینکدین شما بیش از حد مجاز است !")
        @URL(message = "لینک لینکدین نامعتبر !")
        String linkedinUrl
) {
}
