package DSA.Sorting;

import java.util.*;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = { -32, 4, -2, 5, 1, 0 };

        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void selectionSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            int min = arr[i], index = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (min > arr[j]) {
                    min = arr[j];
                    index = j;
                }

            }

            arr[index] = arr[i];
            arr[i] = min;
        }
    }

}