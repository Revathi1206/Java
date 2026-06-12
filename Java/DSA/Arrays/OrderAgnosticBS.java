package Java.DSA.Arrays;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        int arr[] = { 67, 56, 34, 23, 14, 2 };
        int target = 23;
        System.out.println(orderAgnosticBS(arr, target));
    }

    static int orderAgnosticBS(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = (int) (start / 2 + end / 2);
            if (arr[mid] == target)
                return mid;
            if (isAsc) {
                if (arr[mid] < target) {

                    start = mid + 1;
                } else
                    end = mid - 1;
            } else {
                if (arr[mid] < target) {

                    end = mid - 1;
                } else
                    start = mid + 1;
            }

        }
        return -1;
    }
}
