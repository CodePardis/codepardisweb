package ir.codepardis.codepardis.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @Schema(description = "user email address or phone number",
        examples = {
                "test@gmail.com",
                "09393031509",
                "9393031509",
                "+989393031509"
        },
        requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "لطفا ایمیل یا شماره تلفن خود را وارد کنید !")
        String identifier,
        @Schema(description = "user password",
        example = "Asd1234#",
        requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "لطفا پسوورد خود را وارد کنید !")
        String password
) {
}
