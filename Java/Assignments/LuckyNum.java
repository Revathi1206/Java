package Java.Assignments;

// https://leetcode.com/problems/lucky-numbers-in-a-matrix/
public class LuckyNum {
    public static void main(String[] args) {
        int arr[][] = { { 1, 10, 4, 2 }, { 9, 3, 8, 7 }, { 15, 16, 17, 12 } };
        int luckyNum = isLucky(arr);
        System.out.println(luckyNum);

    }

    static int isLucky(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            int min = arr[i][0];
            int index = 0;
            for (int j = 0; j < arr[i].length; j++) {
                if (min > arr[i][j]) {
                    min = arr[i][j];
                    index = j;
                }
            }
            if (isMax(arr, min, index))
                return min;

        }
        return -1;
    }

    static boolean isMax(int[][] arr, int min, int index) {
        int max = min;
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i][index])
                max = arr[i][index];
        }
        if (max == min)
            return true;
        return false;
    }
}
