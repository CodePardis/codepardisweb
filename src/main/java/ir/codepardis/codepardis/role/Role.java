package ir.codepardis.codepardis.role;

public enum Role {
    USER("کاربر عادی"),
    AUTHOR("نویسنده"),
    EDITOR("مدیر"),
    ADMIN("مدیر کل");

    private final String value;

    Role(String value) {
        this.value = value;
    }
}
