import java.util.Scanner;

class Tester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int minSum = Integer.MAX_VALUE;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < size; i++) {
            int num = sc.nextInt();
            int digitSum = 0;
            int temp = num;

            while (temp > 0) {
                digitSum += temp % 10;
                temp /= 10;
            }

            if (digitSum < minSum) {
                minSum = digitSum;
            }
            if (digitSum > maxSum) {
                maxSum = digitSum;
            }
        }

        int result = maxSum - minSum;
        System.out.println("Difference between maximum and minimum sum:" + result);

        sc.close();
    }
}