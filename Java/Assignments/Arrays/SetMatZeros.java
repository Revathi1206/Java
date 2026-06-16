package Assignments.Arrays;

import java.util.*;

public class SetMatZeros {
    public static void main(String[] args) {
        int matrix[][] = { { 8, 3, 6, 9, 7, 8, 0, 6 }, { 0, 3, 7, 0, 0, 4, 3, 8 }, { 5, 3, 6, 7, 1, 6, 2, 6 },
                { 8, 7, 2, 5, 0, 6, 4, 0 }, { 0, 2, 9, 9, 3, 9, 7, 3 } };
        int rows[] = new int[matrix.length];
        int cols[] = new int[matrix[0].length];

        int rowIndex = 0;
        int colIndex = 0;

        // is zeros there in first row

        boolean flag = false;
        for (int i = 0; i < matrix[0].length; i++) {
            if (matrix[0][i] == 0) {
                flag = true;
                break;
            }
        }
        if (flag)
            rowIndex++;

        // is zeros there in first column

        flag = false;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i][0] == 0) {
                flag = true;
                break;
            }
        }
        if (flag)
            colIndex++;

        // is zeors there in other rows and columns

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    boolean isRowThere = false;
                    boolean isColThere = false;
                    for (int k = 0; k < rowIndex; k++) {
                        if (i == rows[k]) {
                            isRowThere = true;
                            break;
                        }

                    }
                    for (int k = 0; k < colIndex; k++) {
                        if (j == cols[k]) {
                            isColThere = true;
                            break;
                        }

                    }

                    if (isRowThere == false)
                        rows[rowIndex++] = i;
                    if (isColThere == false)
                        cols[colIndex++] = j;
                }
            }
        }

        setMatZeros(matrix, rows, cols, rowIndex, colIndex);
        for (int[] i : matrix)
            System.out.print(Arrays.toString(i) + ",");
    }

    static void setMatZeros(int[][] arr, int[] rows, int[] cols, int rowIndex, int colIndex) {
        for (int i = 0; i < rowIndex; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[rows[i]][j] = 0;
            }
        }

        for (int j = 0; j < colIndex; j++) {
            for (int i = 0; i < arr.length; i++) {
                arr[i][cols[j]] = 0;
            }
        }
    }
}
