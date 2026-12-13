import java.util.Scanner;

class Tester {
    public static void rightRotate(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int last = arr[end];
        for (int i = end; i > start; i--) {
            arr[i] = arr[i - 1];
        }
        arr[start] = last;
    }

    public static void rearrange(int[] arr) {
        int n = arr.length;
        boolean expectPositive = true;

        for (int i = 0; i < n; i++) {
            boolean isPositive = arr[i] > 0;

            if (expectPositive && !isPositive) {
                int nextPosIdx = -1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[j] > 0) {
                        nextPosIdx = j;
                        break;
                    }
                }

                if (nextPosIdx == -1) {
                    break;
                }
                rightRotate(arr, i, nextPosIdx);
            } else if (!expectPositive && isPositive) {
                int nextNegIdx = -1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[j] < 0) {
                        nextNegIdx = j;
                        break;
                    }
                }

                if (nextNegIdx == -1) {
                    break;
                }
                rightRotate(arr, i, nextNegIdx);
            }

            expectPositive = !expectPositive;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        rearrange(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
        scanner.close();
    }
}