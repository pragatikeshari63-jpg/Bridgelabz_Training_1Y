interface SecurityUtils {

    // Static method to check password strength
    static boolean isStrongPassword(String password) {

        if (password.length() < 8) return false;

        boolean hasUpper = false;
        boolean hasDigit = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }
            if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }

        return hasUpper && hasDigit;
    }
}

public class SecurityUtilsTest {

    public static void main(String[] args) {

        String password = "Test1234";

        if (SecurityUtils.isStrongPassword(password)) {
            System.out.println("Strong Password");
        } else {
            System.out.println("Weak Password");
        }
    }
}       