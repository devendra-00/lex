import java.util.Scanner;

class Tester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] nums = new int[size];
        for (int i = 0; i < size; i++) {
            nums[i] = sc.nextInt();
        }

        int[] freq = new int[10];

        for (int i = 0; i < size; i++) {
            int current = nums[i];

            if (current == 0) {
                freq[0]++;
                continue;
            }

            while (current > 0) {
                int digit = current % 10;
                freq[digit]++;
                current /= 10;
            }
        }

        for (int num : freq) {
            System.out.print(num + " ");
        }
        sc.close();
    }
}