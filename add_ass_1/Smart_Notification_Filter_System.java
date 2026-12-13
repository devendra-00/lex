import java.util.Scanner;

class Tester {
    public static int[] filterNotifications(String[] notificationsArr) {
        int validCount = 0;

        for (String notification : notificationsArr) {
            int priority = notification.charAt(1) - '0';
            if (priority <= 5) {
                validCount++;
            }
        }

        int[] result = new int[validCount];
        int index = 0;

        for (String notification : notificationsArr) {
            char appCode = notification.charAt(0);
            int priority = notification.charAt(1) - '0';

            if (priority <= 5) {
                int alphabetPosition = appCode - 'A' + 1;
                result[index++] = alphabetPosition * priority;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        String[] notificationsArr = new String[size];
        for (int i = 0; i < size; i++) {
            notificationsArr[i] = sc.next();
        }

        int[] scores = filterNotifications(notificationsArr);
        for (int i = 0; i < scores.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(scores[i]);
        }
        System.out.println();

        sc.close();
    }
}