package Java.DSA.Arrays;

public class SearchInInfiniteArr {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 34, 56, 57, 58, 59, 60, 61, 62,
                63, 64, 65, 66, 67, 68, 69, 707, 71, 73, 75, 77, 79, 80, 86, 98, 102, 344, 567 };
        int target = 16;
        System.out.println(searchEle(arr, target));
    }

    static int searchEle(int[] arr, int target) {
        int start = 0;
        int end = 1;

        while (arr[end] <= target) {
            if (arr[end] == target)
                return end;
            start = end + 1;
            end *= 2;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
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
