package ir.codepardis.codepardis.auth;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @NotBlank(message = "لطفا ایمیل یا شماره تلفن خود را وارد کنید !")
        String identifier,
        @NotBlank(message = "لطفا پسوورد خود را وارد کنید !")
        String password
) {
}
