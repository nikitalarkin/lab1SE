package org.example;

public class BubbleSortCheckSorted {
    public static boolean isArraySorted(int[] arr) {
        int n = arr.length;
        int[] copy = arr.clone();

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (copy[j] > copy[j + 1]) {
                    // swap
                    int temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

        for (int i = 0; i < n - 1; i++) {
            if (copy[i] > copy[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
