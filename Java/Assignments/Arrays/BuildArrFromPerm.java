package Java.Assignments.Arrays;

import java.util.Arrays;

//https://leetcode.com/problems/build-array-from-permutation/
public class BuildArrFromPerm {
    public static void main(String[] args) {
        int arr[] = { 4, 3, 5, 6, 2, 1, 0, 7 };

        int n = arr.length;
        int i = 0;

        while (i < n) {
            if (arr[i] < 1000) {
                if (arr[i] == i) {
                    arr[i] += 1000;
                    i++;
                    continue;
                }

                int temp = arr[i];
                int index = i;
                int realIndex = getIndex(arr, index);

                while (realIndex != -1) {

                    // swaping
                    int newTemp = temp;
                    temp = arr[realIndex];
                    arr[realIndex] = newTemp;

                    arr[realIndex] += 1000;
                    index = realIndex;
                    realIndex = getIndex(arr, index);
                }
            } else
                i++;
        }

        System.out.println(Arrays.toString(arr));
    }

    static int getIndex(int[] arr, int index) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == index)
                return i;
        }
        return -1;
    }
}
