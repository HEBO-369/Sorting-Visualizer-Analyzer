package com.hebo.sortingvisualizer.service.visual;
import java.util.ArrayList;
import java.util.List;

import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationType;
public class VisualHeapSort {

        public static List<AnimationStep> heapSort(int[] array) {
        List<AnimationStep> steps = new ArrayList<>();

        int[] arr = array.clone();
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n, steps);
        }
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            steps.add(new AnimationStep(
                AnimationType.SWAP,
                new int[]{0, i},
                arr.clone()
            ));
            steps.add(new AnimationStep(
                AnimationType.MARK_SORTED,
                new int[]{i},
                arr.clone()
            ));
            heapify(arr, 0, i, steps);
        }
        steps.add(new AnimationStep(
            AnimationType.MARK_SORTED,
            new int[]{0},
            arr.clone()
        ));
        return steps;
    
}
        private static void heapify(int[] arr, int i ,int n ,List<AnimationStep> steps) {
        int largest = i;
        int left = 2 * i + 1; 
        int right = 2 * i + 2;
        if (left < n ) {
            steps.add(new AnimationStep(
                AnimationType.COMPARE,
                new int[]{left, largest},
                arr.clone()
            ));
            if (arr[left] > arr[largest]) {
                largest = left;
            }
        }
        if (right < n ) {
            steps.add(new AnimationStep(
                AnimationType.COMPARE,
                new int[]{right, largest},
                arr.clone()
            ));
            if (arr[right] > arr[largest]) {
                largest = right;
            }
        }
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            steps.add(new AnimationStep(
                AnimationType.SWAP,
                new int[]{i, largest},
                arr.clone()
            ));
            heapify(arr, largest, n, steps);
        }
}

}