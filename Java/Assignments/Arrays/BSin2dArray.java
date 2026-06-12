package Java.Assignments.Arrays;

//Binary Search in 2D array which is sorted row wise and col wise
public class BSin2dArray {
    public static void main(String[] args) {
        int arr[][] = { { 10, 20, 30, 40 }, { 15, 25, 35, 45 }, { 28, 29, 37, 49 }, { 33, 34, 38, 50 } };
        int target = 31;

        // System.out.println(BSIn2D(arr, target));
        System.out.println(optimalBS(arr, target));

    }

    // static boolean BSIn2D(int[][] arr, int target) {
    // int i = 0, j = 0;

    // while (i < arr.length && j < arr[i].length && arr[i][j] <= target) {
    // if (arr[i][j] == target)
    // return true;
    // i++;
    // j++;
    // }

    // // searching in a row
    // int start = 0;
    // int end = j;

    // while (start <= end) {
    // int mid = start + (end - start) / 2;
    // if (arr[i][mid] == target)
    // return true;
    // else if (arr[i][mid] > target)
    // end = mid - 1;
    // else
    // start = mid + 1;
    // }

    // // searching in column
    // start = 0;
    // end = i;

    // while (start <= end) {
    // int mid = start + (end - start) / 2;
    // if (arr[mid][j] == target)
    // return true;
    // else if (arr[mid][j] > target)
    // end = mid - 1;
    // else
    // start = mid + 1;

    // }

    // return false;

    // }

    static boolean optimalBS(int[][] arr, int target) {

        int i = 0, j = arr[i].length - 1;
        while (i < arr.length && j >= 0) {
            if (arr[i][j] == target)
                return true;
            else if (arr[i][j] > target)
                j--;
            else
                i++;
        }
        return false;
    }

}
