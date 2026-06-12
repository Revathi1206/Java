package DSA.Sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[] = { 5, 3, 4, 1, 2 };

        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int pivot = arr[i], index = i;
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > pivot) {
                    arr[j + 1] = arr[j];
                    index = j;
                } else
                    break;
            }
            arr[index] = pivot;
        }
    }
}
