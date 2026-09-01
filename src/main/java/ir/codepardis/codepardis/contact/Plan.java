package ir.codepardis.codepardis.contact;

import lombok.Getter;

@Getter
public enum Plan {
    foundation("پایه"),
    professional("حرفه ای"),
    organizational("سازمانی");

    private final String value;

    Plan(String value) {
        this.value = value;
    }
}
