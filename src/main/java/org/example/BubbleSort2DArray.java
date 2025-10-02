package org.example;

import java.util.Arrays;

public class BubbleSort2DArray {
    public static void bubbleSort2DArrayByColumns(int[][] arr) {
        int rows = arr.length;
        int cols = arr[0].length;

        for (int col = 0; col < cols; col++) {
            for (int i = 0; i < rows - 1; i++) {
                for (int j = 0; j < rows - 1 - i; j++) {
                    if (arr[j][col] > arr[j + 1][col]) {
                        // swap
                        int temp = arr[j][col];
                        arr[j][col] = arr[j + 1][col];
                        arr[j + 1][col] = temp;
                    }
                }
            }
        }
    }

    public static void print2DArray(int[][] arr) {
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }
}
