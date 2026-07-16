// ดูโจทย์ spec และวิธีทำใน README.md
public class PasswordValidator {

    static final int MIN_LEN = 8;
    static final int MAX_LEN = 20;

    static boolean validate(String pw) {
        // TODO: implement ตาม spec ใน README.md (R1-R6)

        if (pw == null) throw new IllegalArgumentException();


        if (pw.length() < 8) return false;
        if (pw.length() > 20) return false;


        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpacebar = false;
        boolean hasEmoij = false;

        for (int i = 0; i < pw.length(); i++) {
            if (Character.isLowerCase(pw.charAt(i))) hasLower = true;
            if (Character.isUpperCase(pw.charAt(i))) hasUpper = true;
            if (Character.isDigit(pw.charAt(i))) hasDigit = true;
            if (Character.isSpaceChar(pw.charAt(i))) hasSpacebar = true;
            if (Character.isEmoji(pw.charAt(i))) hasEmoij = true;
        }
        return hasLower && hasUpper && hasDigit && !hasSpacebar;
    }
}
