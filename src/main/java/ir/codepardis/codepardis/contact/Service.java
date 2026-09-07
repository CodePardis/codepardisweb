package ir.codepardis.codepardis.contact;

import lombok.Getter;

@Getter
public enum Service {
    wordpress("وردپرسی"),
    custom_coded("کدنویسی شده اختصاصی"),
    support("پشتیبانی وبسایت"),
    other("سایر");

    private final String value;

    Service(String value) {
        this.value = value;
    }
}
