import java.util.Scanner;

class Repetitive_Characters_Competitive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }
        String inStr = scanner.nextLine();
        scanner.close();

        StringBuilder outStr = new StringBuilder();
        int n = inStr.length();
        int i = 0;

        while (i < n) {
            char current = inStr.charAt(i);
            int count = 1;

            while (i + 1 < n && inStr.charAt(i + 1) == current) {
                count++;
                i++;
            }

            outStr.append(current);
            if (count > 1) {
                outStr.append(count);
            }

            i++;
        }

        System.out.println(outStr.toString());
    }
}