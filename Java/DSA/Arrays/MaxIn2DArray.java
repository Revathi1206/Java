package Java.DSA.Arrays;

public class MaxIn2DArray {
    public static void main(String[] args) {
        int[][] nums = { { 2, 43, 45 }, { 53, 6, 33, 67 }, { 34, 56 } };

        System.out.println(maxInArray(nums));
    }

    static int maxInArray(int[][] nums) {

        int max = Integer.MIN_VALUE;

        for (int[] i : nums) {
            for (int j : i) {
                if (max < j)
                    max = j;
            }
        }

        return max;
    }
}
