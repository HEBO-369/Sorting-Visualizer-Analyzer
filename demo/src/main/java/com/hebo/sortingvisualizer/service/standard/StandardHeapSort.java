package com.hebo.sortingvisualizer.service.standard;

public class StandardHeapSort {

        public static long[] heapSort_sd(int[] array) {
        long[] metrics = new long[]{0, 0};
        int[] arr = array.clone();
        long start_time = System.nanoTime();

        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n, metrics);
        }
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            metrics[1]++;
            heapify(arr, 0, i, metrics);
        }
        long end_time = System.nanoTime();
        long duration = end_time - start_time;
        return new long[]{metrics[0], metrics[1], duration};
    
}
        private static void heapify(int[] arr, int i ,int n ,long[] metrics) {
        int largest = i;
        int left = 2 * i + 1; 
        int right = 2 * i + 2;
        if (left < n ) {
            metrics[0]++ ;
            if (arr[left] > arr[largest]) {
                largest = left;
            }
        }
        if (right < n ) {
            metrics[0]++;
            if (arr[right] > arr[largest]) {
                largest = right;
            }
        }
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            metrics[1]++;
            heapify(arr, largest, n, metrics);
        }
}

}