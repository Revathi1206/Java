package Java.DSA.Arrays;

public class MinInArray {
    public static void main(String[] args) {
        int arr[] = { 1, 45, 23, 67, 46 };
        System.out.println(minInArray(arr, 0, arr.length - 1));
    }

    static int minInArray(int[] arr, int start, int end) {
        if (arr.length == 0)
            return Integer.MIN_VALUE;

        int min = arr[0];
        for (int i = start; i <= end; i++) {
            if (min > arr[i])
                min = arr[i];
        }
        return min;
    }
}
