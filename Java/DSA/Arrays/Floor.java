package Java.DSA.Arrays;

public class Floor {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
        int target = 1;
        System.out.println(floor(arr, target));
    }

    static int floor(int[] arr, int target) {

        // find the target is smallest than all elements
        if (target < arr[0])
            return -1;
        int start = 0;
        int end = arr.length;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target)
                return target;
            if (arr[mid] > target)
                end = mid - 1;
            else
                start = mid + 1;
        }
        return arr[end];
    }
}
