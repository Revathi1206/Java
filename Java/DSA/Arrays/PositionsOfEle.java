package Java.DSA.Arrays;

public class PositionsOfEle {
    public static void main(String[] args) {
        int arr[] = { 5, 8, 8, 8, 9, 10 };
        int target = 6;

        System.out.print(smallGreaterThanTar(arr, target)[0]);
        System.out.print(smallGreaterThanTar(arr, target)[1]);
        // int first=greatSmallerThanTar(arr,target)

    }

    static int[] smallGreaterThanTar(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;
        int[] pos = new int[2];
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] <= target)
                start = mid + 1;
            else
                end = mid - 1;
        }
        pos[1] = start - 1;
        start = 0;
        end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] < target)
                start = mid + 1;
            else
                end = mid - 1;
        }
        pos[0] = end + 1;
        if (pos[0] > pos[1])
            return new int[] { -1, -1 };
        return pos;

    }
}
