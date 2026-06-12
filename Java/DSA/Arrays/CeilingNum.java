package Java.DSA.Arrays;

public class CeilingNum {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 5, 9, 14, 17, 18 };
        int target = 23;

        System.out.println(ceilingNum(arr, target));
    }

    static int ceilingNum(int[] arr, int target) {

        // if the target is greater than all the elemenst in the array
        if (arr[arr.length - 1] < target)
            return -1;

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target)
                return arr[mid];
            if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return arr[start];
    }
}
