package Java.DSA.Arrays;

import java.util.*;

public class Basic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[];
        // System.out.println(arr[0]); // gives you error

        int nums[] = new int[3];
        char chars[] = new char[3];
        String str[] = new String[4];
        System.out.println(nums[0]);// prints "0"
        System.out.println(chars[0]);// prints ""
        System.out.println(str[0]);// prints "null "

        // for each loop
        for (int n : nums)
            System.out.println(n);

        // 2D arrays

        // int[][] arrs2 = new int[3][];
        int[][] arrs2 = { { 1, 2 }, { 4, 5, 6, 7 }, { 1, 3, 4 } };// different no of columns

    }
}
