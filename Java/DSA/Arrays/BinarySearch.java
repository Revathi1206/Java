package Java.DSA.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 12, 54, 67, 89, 102, 123, 134, 167 };
        int target = 102;
        System.out.println(binarySearch(arr, target));
    }

    static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (int) (start / 2 + end / 2);
            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                start = mid + 1;

            else
                end = mid - 1;

        }
        return -1;
    }
}
