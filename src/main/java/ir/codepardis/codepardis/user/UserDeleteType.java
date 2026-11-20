package ir.codepardis.codepardis.user;

import lombok.Getter;

@Getter
public enum UserDeleteType {
    soft("نرم"),
    hard("سخت");
    private final String value;

    UserDeleteType(String value) {
        this.value = value;
    }
}
