package Java.DSA.Arrays;

public class RevArray {
    public static void main(String[] args) {
        int arr[] = { 3, 32, 133, 2, 5, 89 };
        int start = 0, end = 5;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        for (int i = 0; i < 6; i++) {
            System.out.println(arr[i]);
        }

    }
}
