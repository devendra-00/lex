import java.util.Scanner;

class Tester {
    public static int maxMeetingAttendance(String str) {
        boolean[] present = new boolean[26];
        int currentCount = 0;
        int maxCount = 0;

        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';

            if (present[idx]) {
                present[idx] = false;
                currentCount--;
            } else {
                present[idx] = true;
                currentCount++;
                if (currentCount > maxCount) {
                    maxCount = currentCount;
                }
            }
        }

        return maxCount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int maxAttendance = maxMeetingAttendance(str);
        System.out.println(maxAttendance);
        sc.close();
    }
}