package ir.codepardis.codepardis.permission;

import jakarta.validation.constraints.NotBlank;

public record CreatePermissionRequestDTO (
    @NotBlank(message = "لطفا نام منبع را وارد کنید !")
    String resource
){}

