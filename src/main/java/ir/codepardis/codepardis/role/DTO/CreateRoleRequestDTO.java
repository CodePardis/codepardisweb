package ir.codepardis.codepardis.role.DTO;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record CreateRoleRequestDTO(
        @NotBlank(message = "لطفا نام نقش مورد نظر را وارد کنید !")
        String name,
        @NotBlank(message = "لطفا توضیحات نقش را وارد کنید !")
        String description,
        Set<String> permissions
){}

