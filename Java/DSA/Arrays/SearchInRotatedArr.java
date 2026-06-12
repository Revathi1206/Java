package Java.DSA.Arrays;

// https://leetcode.com/problems/search-in-rotated-sorted-array/description/
public class SearchInRotatedArr {
    public static void main(String[] args) {
        int arr[] = { 9 };
        int target = 8;

        int pivot = largest(arr);
        int leftIndex = BS(arr, 0, pivot, target);
        int rightIndex = BS(arr, pivot + 1, arr.length - 1, target);
        System.out.println(leftIndex);
        System.out.println(rightIndex);
        System.out.println(pivot);

    }

    static int BS(int[] nums, int start, int end, int target) {

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target)
                return mid;
            else if (nums[mid] > target)
                end = mid - 1;
            else
                start = mid + 1;
        }
        return -1;
    }

    static int largest(int arr[]) {
        if (arr.length == 1)
            return 0;
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid + 1])
                return mid;
            if (mid > start && arr[mid] < arr[mid - 1])
                return mid - 1;
            else if (arr[mid] >= arr[start])
                start = mid + 1;
            else
                end = mid - 1;
        }
        return -1;
    }
}
