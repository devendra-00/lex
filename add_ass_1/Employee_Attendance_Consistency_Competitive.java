import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Employee_Attendance_Consistency_Competitive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();

        int[][] attendance = new int[R][C];
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                attendance[i][j] = sc.nextInt();
            }
        }

        List<String> eligibleIds = new ArrayList<>();

        for (int i = 0; i < R; i++) {
            int presentDays = 0;
            for (int j = 0; j < C; j++) {
                if (attendance[i][j] == 1) {
                    presentDays++;
                }
            }

            // Strictly greater than C / 2 (using integer multiplication avoids floating-point issues)
            if (presentDays * 2 > C) {
                eligibleIds.add(String.valueOf(i));
            }
        }

        if (eligibleIds.isEmpty()) {
            System.out.println("No eligible employees");
        } else {
            System.out.println(String.join(",", eligibleIds));
        }

        sc.close();
    }
}