package DSA.Sorting;

import java.util.*;

public class CyclicSort {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 3, 1, 4 };
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] != i + 1) {
                swap(arr, i, correct);
            } else
                i++;
        }

    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
