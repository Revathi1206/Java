package Java.DSA.Arrays;

public class RotationCount {
    public static void main(String[] args) {
        int arr[] = { 17, 19 };
        int pivot = findPivot(arr);
        System.out.println("no of rotations: " + (pivot + 1));

    }

    static int findPivot(int arr[]) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < arr.length - 1 && arr[mid] > arr[mid + 1])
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
