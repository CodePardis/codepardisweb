package ir.codepardis.codepardis.user;

public enum UserStatus {
    pending("حساب درحال تکمیل شدن"),
    active("حساب فعال"),
    suspended("حساب معلق"),
    banned("حساب غیرفعال"),
    deleted("حساب حذف شده");

    private final String value;

    UserStatus(String value) {
        this.value = value;
    }
}
