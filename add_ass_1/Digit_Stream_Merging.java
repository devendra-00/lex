import java.util.*;

class Tester {
    static List<Integer> digits(int[] arr, boolean reverse) {
        List<Integer> out = new ArrayList<>();
        for (int n : arr) {
            String s = String.valueOf(n);
            for (int i = reverse ? s.length() - 1 : 0; reverse ? i >= 0 : i < s.length(); i += reverse ? -1 : 1) {
                out.add(s.charAt(i) - '0');
            }
        }
        return out;
    }

    public static int[] mergeDigitStreams(int[] nums1, int[] nums2) {
        List<Integer> a = digits(nums1, false);
        List<Integer> b = digits(nums2, true);
        int[] res = new int[a.size() + b.size()];

        int i = 0, j = 0, k = 0;
        while (i < a.size() && j < b.size()) {
            res[k++] = a.get(i++);
            res[k++] = b.get(j++);
        }
        while (i < a.size()) res[k++] = a.get(i++);
        while (j < b.size()) res[k++] = b.get(j++);
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size1 = sc.nextInt(), size2 = sc.nextInt();
        int[] nums1 = new int[size1], nums2 = new int[size2];
        for (int i = 0; i < size1; i++) nums1[i] = sc.nextInt();
        for (int i = 0; i < size2; i++) nums2[i] = sc.nextInt();

        for (int d : mergeDigitStreams(nums1, nums2)) {
            System.out.print(d + " ");
        }
        sc.close();
    }
}