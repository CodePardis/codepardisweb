package ir.codepardis.codepardis.contact;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public record CreateContactRequestDTO(
        @Schema(description = "user full name",
                example = "امیرحسین شهریارنژاد",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "لطفا نام و نام خانوادگی خود را ذکر کنید !")
        @Pattern(
                regexp = "^[آ-ی\\s]+$",
                message = "لطفاً فقط حروف فارسی وارد کنید!"
        )
        String fullName,
        @Schema(description = "user email",
                example = "test@gmail.com",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @Email(message = "لطفا یک ایمیل معتبر وارد کنید !")
        String email,
        @Schema(description = "user phone number",
                examples = {
                        "09393031509",
                        "9393031509",
                        "+989393031509"
                },
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "لطفا شماره تلفن خود را وارد کنید !")
        @Pattern(
                regexp = "^(09|9)[0-9۰-۹]{9}$|^\\+989[0-9۰-۹]{9}$",
                message = "فرمت شماره تلفن اشتباه است!"
        )
        @Size(max = 13, min = 10, message = "طول شماره تلفن نامعتبر است !")
        String phoneNumber,
        @Schema(description = "user selected plan",
                examples = {
                        "foundation",
                        "professional",
                        "organizational"
                },
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "لطفا پلن خود را انتخاب کنید !")
        Plan plan,
        @Schema(description = "user selected service",
                examples = {
                        "wordpress",
                        "custom_coded",
                        "support",
                        "other"
                },
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "لطفا خدمت مورد نظر را انتخاب کنید !")
        Service service,
        @Schema(description = "user description",
                example = "نیاز به یک سایت فروشگاهی با بودجه ۵۰ میلیون تومان و بازه زمانی ۳ ماه دارم",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "لطفا توضیحات پروژه را ذکر کنید !")
        String description
) {
}
