package ir.codepardis.codepardis.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequestDTO(
        @Schema(description = "user first name",
        example = "امیرحسین",
        requiredMode = Schema.RequiredMode.REQUIRED)
        @Pattern(
                regexp = "^[آ-ی\\s]+$",
                message = "لطفاً فقط حروف فارسی وارد کنید!"
        )
        @NotBlank(message = "لطفا نام خود را وارد کنید !")
        String firstName,
        @Schema(description = "user last name",
                example = "شهریارنژاد",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @Pattern(
                regexp = "^[آ-ی\\s]+$",
                message = "لطفاً فقط حروف فارسی وارد کنید!"
        )
        @NotBlank(message = "لطفا نام خانوادگی خود را وارد کنید !")
        String lastName,
        @Schema(description = "user email",
                example = "test@gmail.com",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @Email(message = "لطفا یک ایمیل معتبر وارد کنید !")
        @NotBlank(message = "لطفا ایمیل خود را وارد کنید !")
        String email,
        @Schema(description = "user phone number",
                examples = {
                        "09393031509",
                        "9393031509",
                        "+989393031509"
                },
                requiredMode = Schema.RequiredMode.REQUIRED)
        @Pattern(
                regexp = "^(09|9)[0-9۰-۹]{9}$|^\\+989[0-9۰-۹]{9}$",
                message = "فرمت شماره تلفن اشتباه است!"
        )
        @Size(max = 13, min = 10, message = "طول شماره تلفن نامعتبر است !")
        @NotBlank(message = "لطفا شماره تلفن خود را وارد کنید !")
        String phoneNumber,
        @Schema(description = "user password",
                example = "Asd1234#",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d]).+$",
                message = "رمز عبور باید حداقل شامل یک حرف بزرگ، یک حرف کوچک، یک عدد و یک کاراکتر خاص باشد!"
        )
        @Size(min = 8, max = 20, message = "پسوورد شما باید بین 8 تا 20 کاراکتر باشد !")
        @NotBlank(message = "لطفا رمز عبور خود را وارد کنید !")
        String password
) {
}
