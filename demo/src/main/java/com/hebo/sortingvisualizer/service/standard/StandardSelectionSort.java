package com.hebo.sortingvisualizer.service.standard;

public class StandardSelectionSort {
    
    public static long[] selectionSort_sd(int[] array) {
        long comparisons = 0 ;
        long interchanges = 0 ;
        int[] arr = array.clone();
        long start_time = System.nanoTime();
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            int temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
            interchanges++;
        }
        long end_time = System.nanoTime();
        long duration = end_time - start_time;
        return new long[]{comparisons, interchanges,duration};
    }
    
}
