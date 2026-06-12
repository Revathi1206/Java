package Java.Assignments.Arrays;

//https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/
import java.util.Arrays;

public class MatrixRotation {
    public static void main(String[] args) {
        int mat[][] = { { 0, 1 }, { 1, 0 } };
        int target[][] = { { 0, 1 }, { 1, 1 } };

        System.out.println(rotateMat(mat, target));

    }

    static void transpose(int mat[][]) {
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }

    static void reverse(int mat[][]) {
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[i][n - j - 1];
                mat[i][n - j - 1] = temp;
            }
        }
    }

    static boolean isEqual(int mat[][], int target[][]) {
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] != target[i][j])
                    return false;
            }
        }
        return true;
    }

    static boolean rotateMat(int mat[][], int target[][]) {
        for (int i = 0; i < 4; i++) {
            transpose(mat);
            reverse(mat);

            if (isEqual(mat, target))
                return true;
        }
        return false;

    }

}
