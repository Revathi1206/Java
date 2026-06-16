package DSA.Sorting;

import java.util.*;

public class AllMissingNums {
    public static void main(String[] args) {
        int arr[] = { 4, 3, 1, 2, 8, 7, 2, 3 };

        sort(arr);
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1)
                ans.add(i + 1);
        }

    }

    static void sort(int arr[]) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[correct] != arr[i]) {
                swap(arr, correct, i);
            } else {
                i++;

            }
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
