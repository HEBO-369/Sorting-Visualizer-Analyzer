package com.hebo.sortingvisualizer.service.standard;

public class StandardMergeSort {


        public static long[] mergeSort_sd(int[] array) {
        long[] metrics = new long[]{0, 0};
        int[] arr = array.clone();
        long start_time = System.nanoTime();

        mergeSortٍSplitter(arr, metrics);

        long end_time = System.nanoTime();
        long duration = end_time - start_time;
        return new long[]{metrics[0], metrics[1], duration};
    }




        public static void mergeSortٍSplitter(int[] arr, long[] metrics) {
        int n = arr.length;
        if (n < 2) {
            return;
        }
        int mid = n / 2;
        int[] left = new int[mid];
        int[] right = new int[n - mid];
        for (int i = 0; i < mid; i++) {
            left[i] = arr[i];
        }
        for (int i = mid; i < n; i++) {
            right[i - mid] = arr[i];
        }
        mergeSortٍSplitter(left, metrics);
        mergeSortٍSplitter(right, metrics);
        merge(left, right, arr, metrics);


        };
        private static void merge(int[] left, int[] right, int[] arr, long[] metrics) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            metrics[0]++;
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
                metrics[1]++;
            } else {
                arr[k++] = right[j++];
                metrics[1]++;
            }
        }
        while (i < left.length) {
            arr[k++] = left[i++];
            metrics[1]++;
        }
        while (j < right.length) {
            arr[k++] = right[j++];
            metrics[1]++;
        }
    
    
}
}
