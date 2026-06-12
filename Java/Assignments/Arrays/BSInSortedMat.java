package Java.Assignments.Arrays;

import java.util.*;

public class BSInSortedMat {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };

        System.out.println(Arrays.toString(search(arr, 12)));
    }

    static int[] BS(int arr[][], int start, int end) {
        int mid = start + (end - start) / 2;
    }

    static int[] search(int arr[][], int target) {
        int rows = arr.length;
        int cols = arr[0].length;

        if (rows == 1)
            BS(arr, 0, 0, 0, cols - 1);
    }
}
