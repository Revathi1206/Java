package Java.Assignments.Arrays;

import java.util.*;

// https://leetcode.com/problems/plus-one/

public class OnePlus {
    public static void main(String[] args) {
        int[] arr = { 9, 9, 9, 9 };
        System.out.println(Arrays.toString(plusOne(arr)));

    }

    static int[] plusOne(int[] arr) {
        if (arr[arr.length - 1] < 9) {
            arr[arr.length - 1] += 1;
            return arr;
        }
        int i = arr.length - 1;
        while (i >= 0 && arr[i] == 9) {
            arr[i] = 0;
            i--;
        }
        if (i >= 0) {
            arr[i] += 1;
            return arr;
        }

        int dupArr[] = new int[arr.length + 1];
        dupArr[0] = 1;
        return dupArr;

    }
}
