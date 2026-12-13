import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class Validate_Password_Competitive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }
        String inStr = scanner.nextLine();
        String outStr = validatePassword(inStr);
        System.out.println(outStr);
    }

    private static String validatePassword(String inStr) {
        if (inStr == null || inStr.length() < 8) {
            return "Invalid";
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        boolean hasConsecutive = false;
        boolean hasRepetitive = false;

        Set<Character> seen = new HashSet<>();

        for (int i = 0; i < inStr.length(); i++) {
            char ch = inStr.charAt(i);

            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else hasSpecial = true;

            if (i > 0 && ch == inStr.charAt(i - 1)) hasConsecutive = true;
            if (!seen.add(ch)) hasRepetitive = true;

        }

        if (hasUpper && hasLower && hasDigit && hasSpecial && !hasConsecutive) return "Strong";
        else if (hasUpper && hasDigit && hasSpecial && !hasRepetitive) return "Partially Strong";
        else if (!hasSpecial) return "Weak";
        else return "Invalid";
    }
}