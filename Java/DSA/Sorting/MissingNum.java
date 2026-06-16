package DSA.Sorting;

//https://leetcode.com/problems/missing-number/description/
import java.util.*;

public class MissingNum {
    public static void main(String[] args) {
        // as the range is from 0 to n , we can use cyclic sort
        int arr[] = { 9, 6, 4, 2, 3, 5, 7, 0, 1 };
        sort(arr);

        // checking which number is missed
        System.out.println(missedNum(arr));

    }

    static int missedNum(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] == n)
                return i;
        }
        return n;
    }

    static void sort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i];
            if (correct < arr.length && arr[i] != i) {
                swap(arr, i, correct);
            } else
                i++;
        }
    }

    static void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
