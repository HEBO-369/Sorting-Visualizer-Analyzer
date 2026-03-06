package com.hebo.sortingvisualizer.service.standard;

public class StandardBubbleSort {
    
    public static long[] bubbleSort_sd(int[] array) {
        long comparisons = 0 ;
        long interchanges = 0 ;
        int[] arr = array.clone();
        long start_time = System.nanoTime();
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    interchanges++;
                }
            }
        }
        long end_time = System.nanoTime();
        long duration = end_time - start_time;
        return new long[]{comparisons, interchanges,duration};
    }
    
}
