
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Digit_Duplication_Using_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int size = sc.nextInt();
        int[] numsArr = new int[size];
        for (int i = 0; i < size; i++) {
            numsArr[i] = sc.nextInt();
        }
        sc.close();

        int[] res = duplicateDigits(numsArr);

        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
    }

    private static int[] duplicateDigits(int[] numsArr) {
        List<Integer> expanded = new ArrayList<>();

        for (int num : numsArr) {
            int freq = num % 10;
            int val = num / 10;

            for (int f = 0; f < freq; f++) {
                expanded.add(val);
            }
        }

        int[] res = new int[expanded.size()];
        for (int i = 0; i < expanded.size(); i++) {
            res[i] = expanded.get(i);
        }

        return res;
    }
}