package Assignments.Arrays;

import java.util.*;

public class SpiralMat {
    public static void main(String[] args) {

        int[][] mat = { { 1, 2 }, { 3, 4 }, { 5, 6 }, { 7, 8 }, { 9, 10 } };
        int rows = mat.length;
        int cols = mat[0].length;

        int startRow = 0;
        int endRow = rows - 1;
        int startCol = 0;
        int endCol = cols - 1;

        int spiralOutput[] = new int[rows * cols];
        int index = 0;

        while (startCol <= endCol && startRow <= endRow) {

            int i, j;
            // top
            for (j = startCol; j <= endCol; j++) {
                spiralOutput[index++] = mat[startRow][j];
            }
            // right
            for (i = startRow + 1; i <= endRow; i++) {
                spiralOutput[index++] = mat[i][endCol];

            }

            // bottom
            for (j = endCol - 1; j >= startCol; j--) {
                spiralOutput[index++] = mat[endRow][j];
            }

            // left

            for (i = endRow - 1; i > startRow; i--) {
                spiralOutput[index++] = mat[i][startCol];

            }

            startCol++;
            endCol--;
            startRow++;
            endRow--;
        }

        System.out.println(Arrays.toString(spiralOutput));

    }

}
