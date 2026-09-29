package ir.codepardis.codepardis.common.util;

public final class PhoneNumberUtils {

    private PhoneNumberUtils() {
    }

    public static String normalize(String phone) {

        if (phone.startsWith("+98")) {
            return phone;
        }

        if (phone.startsWith("09")) {
            return "+98" + phone.substring(1);
        }

        if (phone.startsWith("9")) {
            return "+98" + phone;
        }

        return phone;
    }
    public static boolean isPhoneNumber(String phoneNumber) {
        return phoneNumber != null &&
                phoneNumber.matches("^(09|9|\\+989)\\d{9}$");
    }

}

