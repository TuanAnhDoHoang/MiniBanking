package extension;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidation {
    // Biểu thức chính quy kiểm tra định dạng email phổ biến
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    private static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    public static boolean checkEmail(String email) {
        if (email == null) {
            return false;
        }
        Matcher matcher = PATTERN.matcher(email);
        return matcher.matches();
    }
}
