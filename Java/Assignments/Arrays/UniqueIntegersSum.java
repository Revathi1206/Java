package Java.Assignments.Arrays;

import java.util.Arrays;

//https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/
public class UniqueIntegersSum {
    public static void main(String[] args) {

        int n = 5;
        int[] arr = sumZero(n);
        System.out.println(Arrays.toString(arr));

    }

    static int[] sumZero(int n) {

        if (n == 1)
            return new int[] { 0 };
        int[] arr = new int[n];
        int start = (n / 2) * -1;
        if (n % 2 == 0) {
            for (int i = 0; i < n; i++) {
                if (start == 0)
                    start++;
                arr[i] = start++;
            }

        } else {
            arr[0] = 0;
            for (int i = 1; i < n; i++) {
                if (start == 0)
                    start++;
                arr[i] = start++;
            }
        }

        return arr;
    }
}
