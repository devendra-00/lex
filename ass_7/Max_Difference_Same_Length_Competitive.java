import java.util.*;

class Tester {
    public static int[] maxDigitSumDiff(int[] numsArr) {
        int[] minSum = new int[10], maxSum = new int[10], count = new int[10];
        Arrays.fill(minSum, Integer.MAX_VALUE);
        Arrays.fill(maxSum, Integer.MIN_VALUE);

        for (int n : numsArr) {
            int sum = 0, digits = 0;
            for (int t = n; t > 0; t /= 10) {
                sum += t % 10;
                digits++;
            }
            minSum[digits] = Math.min(minSum[digits], sum);
            maxSum[digits] = Math.max(maxSum[digits], sum);
            count[digits]++;
        }

        int bestDigits = 0, bestDiff = 0;
        for (int d = 1; d <= 9; d++) {
            if (count[d] >= 2 && maxSum[d] - minSum[d] > bestDiff) {
                bestDiff = maxSum[d] - minSum[d];
                bestDigits = d;
            }
        }
        return new int[]{bestDigits, bestDiff};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] numsArr = new int[size];
        for (int i = 0; i < size; i++) numsArr[i] = sc.nextInt();
        System.out.println(Arrays.toString(maxDigitSumDiff(numsArr)));
        sc.close();
    }
}