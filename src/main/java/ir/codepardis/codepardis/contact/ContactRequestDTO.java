package ir.codepardis.codepardis.contact;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ContactRequestDTO(
        @NotBlank(message = "لطفا نام و نام خانوادگی خود را ذکر کنید !")
        String fullName,
        @Email(message = "لطفا یک ایمیل معتبر وارد کنید !")
        String email,
        @NotBlank(message = "لطفا شماره تلفن خود را وارد کنید !")
        @Pattern(regexp = "^09[0-9۰-۹]{9}$")
        String phoneNumber,
        @NotNull(message = "لطفا پلن خود را انتخاب کنید !")
        Plan plan,
        @NotNull(message = "لطفا خدمت مورد نظر را انتخاب کنید !")
        Service service,
        @NotBlank(message = "لطفا توضیحات پروژه را ذکر کنید !")
        String description
) {
}
