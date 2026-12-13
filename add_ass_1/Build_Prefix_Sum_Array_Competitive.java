import java.util.Scanner;

class Build_Prefix_Sum_Array_Competitive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] numsArr = new int[size];
        for (int i = 0; i < size; i++) {
            numsArr[i] = sc.nextInt();
        }

        int[] outArr = new int[size];
        if (size > 0) {
            outArr[0] = numsArr[0];
            for (int i = 1; i < size; i++) {
                outArr[i] = outArr[i - 1] + numsArr[i];
            }
        }

        for (int value : outArr) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}