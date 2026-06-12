package Java.DSA.Arrays;

import java.util.*;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] nums = { { 13, 53, 21 }, { 34, 67, 1, 78 }, { 3, 89, 23 } };
        int target = 9;

        System.out.println(Arrays.toString(search(nums, target)));
    }

    static int[] search(int[][] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                if (target == nums[i][j]) {
                    // int[] indices = { i, j };

                    // return indices;
                    return new int[] { i, j };  //same like int[] a= {i,j};
                }

            }
        }
        int[] indices = { -1, -1 };
        return indices;
    }
}
