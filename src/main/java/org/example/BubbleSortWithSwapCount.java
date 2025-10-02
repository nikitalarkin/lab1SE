package org.example;

public class BubbleSortWithSwapCount {
    public static int bubbleSortWithSwapCount(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean flag = false;
            for (int j = 0; j < arr.length-1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                    count++;
                }
            }

            if (!flag) {
                break;
            }
        }

        return count;
    }
}
