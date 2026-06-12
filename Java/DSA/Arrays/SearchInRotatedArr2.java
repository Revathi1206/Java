package Java.DSA.Arrays;

//https://leetcode.com/problems/search-in-rotated-sorted-array-ii/description/

public class SearchInRotatedArr2 {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 4, 5, 0, 1, 1, 2, 3 };
        int target = 1;
        int pivot = largest(arr);
        int leftIndex = BS(arr, 0, pivot, target);
        int rightIndex = BS(arr, pivot + 1, arr.length - 1, target);
        System.out.println(leftIndex);
        System.out.println(rightIndex);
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

    static int largest(int arr[]) { // finding largest in the Rotated Array with duplicates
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
            // if the elements of start,end and middle are equal then skip the duplicates
            if (arr[mid] == arr[start] && arr[mid] == arr[end]) {

                // check whether start and end are pivot before skipping
                if (arr[start] > arr[start + 1])
                    return start;
                start += 1;
                if (arr[end] < arr[end - 1])
                    return end - 1;
                end -= 1;
            } else if (arr[start] <= arr[mid] && arr[end] < arr[mid])
                start = mid + 1;
            else
                end = mid - 1;
        }
        return -1;
    }
}
