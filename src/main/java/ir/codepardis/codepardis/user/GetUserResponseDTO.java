package ir.codepardis.codepardis.user;

public record GetUserResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        UserStatus status,
        boolean emailVerified,
        boolean phoneNumberVerified,
        UserRoleResponseDTO role
) {
}
