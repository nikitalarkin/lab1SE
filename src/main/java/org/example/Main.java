package org.example;
import java.util.Arrays;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        int[] arr1 = {5, 1, 4, 2, 8};
        System.out.println("swaps: " + BubbleSortWithSwapCount.bubbleSortWithSwapCount(arr1));
        System.out.println("sorted: " + Arrays.toString(arr1));

        String[] arr2 = {"narxoz", "almaty", "bubble", "encapsulation"};
        BubbleSortStrings.bubbleSortStrings(arr2);
        System.out.println("sorted Strings: " + Arrays.toString(arr2));

        int[][] arr3 = {{5,1,9},{8,7,2},{3,4,6}};
        BubbleSort2DArray.bubbleSort2DArrayByColumns(arr3);
        System.out.println("sorted 2D Array:");
        BubbleSort2DArray.print2DArray(arr3);

        int[] arr4 = {34, 3, 31, 98, 92, 23};
        BubbleSortDescending.bubbleSortDescending(arr4);
        System.out.println("descending: " + Arrays.toString(arr4));

        int[] arr5 = new Random().ints(1000, 1, 1001).toArray();
        long start = System.nanoTime();
        BubbleSortWithTimer.bubbleSort(arr5);
        long end = System.nanoTime();
        System.out.printf("bubbleSortWithTimer: %.6f sec%n", (end-start)/1_000_000_000.0);

        int[] arr6 = {12, 11, 13, 5, 6};
        BubbleSortWithTracking.bubbleSortWithTracking(arr6);

        int[] arr7 = {1, 2, 3, 4, 5};
        System.out.println("is sorted " + BubbleSortCheckSorted.isArraySorted(arr7));
    }
}