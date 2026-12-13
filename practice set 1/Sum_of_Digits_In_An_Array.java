import java.util.Scanner;

class Sum_Of_Digits_In_An_Array_Competitive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int size = scanner.nextInt();
        int[] numsArr = new int[size];

        for (int i = 0; i < size; i++) {
            numsArr[i] = scanner.nextInt();
        }
        scanner.close();

        int[] outArr = sumOfDigitsArray(numsArr);

        for (int i = 0; i < outArr.length; i++) {
            System.out.print(outArr[i]+" ");
        }
    }

    private static int[] sumOfDigitsArray(int[] numsArr) {
        int length = numsArr.length;
        int[] outArr = new int[length];

        for (int i = 0; i < length; i++) {
            int current = numsArr[i];
            int total = 0;

            while (current > 0) {
                total += current % 10; // Extract last digit and add to sum
                current /= 10;       // Drop last digit
            }

            outArr[i] = total;
        }

        return outArr;
    }
}