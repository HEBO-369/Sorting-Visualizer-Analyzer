package com.hebo.sortingvisualizer.service.standard;

public class StandardQuickSort {
    
     public static long[] quickSort_sd(int[] array) {
        long metrics[] = new long[]{0, 0};
        int[] arr = array.clone();
        long start_time = System.nanoTime();
        quickSortHelper(arr, 0, arr.length - 1, metrics);
        long end_time = System.nanoTime();
        long duration = end_time - start_time;
        return new long[]{metrics[0], metrics[1], duration};
    }

    private static void quickSortHelper(int[] arr, int low, int high, long[] metrics) {
        if (low < high) {
            int pi = partition(arr, low, high, metrics);
            quickSortHelper(arr, low, pi - 1, metrics);
            quickSortHelper(arr, pi + 1, high, metrics);
        }
    }

    private static int partition(int[] arr, int low, int high, long[] metrics) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            metrics[0]++;
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                metrics[1]++;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        metrics[1]++;
        return i + 1;
    }


}
