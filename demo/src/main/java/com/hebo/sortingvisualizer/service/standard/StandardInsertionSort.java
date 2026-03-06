package com.hebo.sortingvisualizer.service.standard;

public class StandardInsertionSort {
    
    public static long[] insertionSort_sd(int[] array) {
        long comparisons = 0 ;
        long interchanges = 0 ;
        int[] arr = array.clone();
        long start_time = System.nanoTime();
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                comparisons++;
                arr[j + 1] = arr[j];
                j--;
                interchanges++;
            }
            if (j >= 0) {
                comparisons++;
            }
            arr[j + 1] = key;
            interchanges++;
        }
        long end_time = System.nanoTime();
        long duration = end_time - start_time;
        return new long[]{comparisons, interchanges,duration};
    }
    
}
