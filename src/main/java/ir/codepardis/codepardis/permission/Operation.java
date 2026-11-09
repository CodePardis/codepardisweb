package ir.codepardis.codepardis.permission;

import lombok.Getter;

@Getter
public enum Operation {
    create("خواندن"),
    read("نوشتن"),
    update("تغییر"),
    delete("حذف"),
    all("دسترسی کامل");

    private final String value;

    Operation(String value) {
        this.value = value;
    }
}
