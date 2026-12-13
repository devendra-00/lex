import java.util.Scanner;

class Product_Of_Digits_Except_Zero_Competitive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] numsArr = new int[size];
        for (int i = 0; i < size; i++) {
            numsArr[i] = sc.nextInt();
        }

        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            int number = numsArr[i];
            int product = 1;

            while (number > 0) {
                int digit = number % 10;
                if (digit != 0) {
                    product *= digit;
                }
                number /= 10;
            }

            result[i] = product;
        }

        for (int value : result) {
            System.out.println(value);
        }

        sc.close();
    }
}