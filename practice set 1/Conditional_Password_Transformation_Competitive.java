class Conditional_Password_Transformation_Competitive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) {
            sc.close();
            return;
        }
        String password = sc.nextLine();
        sc.close();

        System.out.println(transformPassword(password));
    }

    private static String transformPassword(String password) {
        if (password == null || password.length() < 5) {
            return "NA";
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (isVowel(ch)) {
                result.append('V');
            } else if (Character.isLetter(ch)) {
                result.append('C');
            } else if (Character.isDigit(ch)) {
                int digit = ch - '0';
                result.append(digit * digit);
            } else {
                result.append('S');
            }
        }

        return result.toString();
    }

    private static boolean isVowel(char ch) {
        char lower = Character.toLowerCase(ch);
        return lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u';
    }
}