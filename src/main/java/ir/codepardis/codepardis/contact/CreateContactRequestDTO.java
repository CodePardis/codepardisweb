package ir.codepardis.codepardis.contact;

import jakarta.validation.constraints.*;

public record CreateContactRequestDTO(
        @NotBlank(message = "لطفا نام و نام خانوادگی خود را ذکر کنید !")
        @Pattern(
                regexp = "^[آ-ی\\s]+$",
                message = "لطفاً فقط حروف فارسی وارد کنید!"
        )
        String fullName,
        @Email(message = "لطفا یک ایمیل معتبر وارد کنید !")
        String email,
        @NotBlank(message = "لطفا شماره تلفن خود را وارد کنید !")
        @Pattern(
                regexp = "^(09|9)[0-9۰-۹]{9}$|^\\+989[0-9۰-۹]{9}$",
                message = "فرمت شماره تلفن اشتباه است!"
        )
        @Size(max = 13, min = 10, message = "طول شماره تلفن نامعتبر است !")
        String phoneNumber,
        @NotNull(message = "لطفا پلن خود را انتخاب کنید !")
        Plan plan,
        @NotNull(message = "لطفا خدمت مورد نظر را انتخاب کنید !")
        Service service,
        @NotBlank(message = "لطفا توضیحات پروژه را ذکر کنید !")
        String description
) {
}
