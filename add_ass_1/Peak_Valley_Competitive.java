import java.util.Scanner;

class Tester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] numsArr = new int[size];
        for (int i = 0; i < size; i++) {
            numsArr[i] = sc.nextInt();
        }

        long maxProduct = 0;
        for (int i = 1; i < size - 1; i++) {
            int prev = numsArr[i - 1];
            int curr = numsArr[i];
            int next = numsArr[i + 1];

            boolean isPeak = (curr > prev) && (curr > next);
            boolean isValley = (curr < prev) && (curr < next);

            if (isPeak || isValley) {
                long product = (long) prev * curr * next;
                if (product > maxProduct) {
                    maxProduct = product;
                }
            }
        }

        System.out.println(maxProduct);
        sc.close();
    }
}