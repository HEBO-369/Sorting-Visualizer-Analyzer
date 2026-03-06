package com.hebo.sortingvisualizer.service.visual;

import java.util.ArrayList;
import java.util.List;

import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationType;

public class VisualQuickSort {
    
public static List<AnimationStep>  quickSort(int[] array) {
        List<AnimationStep> steps = new ArrayList<>();
        int[] arr = array.clone();
        quickSortHelper(arr, 0, arr.length - 1, steps);
        return steps;
    }

    private static void quickSortHelper(int[] arr, int low, int high, List<AnimationStep> steps) {
        if(low <= high) {
            steps.add(new AnimationStep(
                AnimationType.SUBARRAY,
                new int[]{low, high},
                arr.clone()
            ));
        }
        if (low < high) {
            int pi = partition(arr, low, high, steps);
            steps.add(new AnimationStep(
                AnimationType.MARK_SORTED,
                new int[]{pi},
                arr.clone()
            ));

            quickSortHelper(arr, low, pi - 1, steps);

            quickSortHelper(arr, pi + 1, high, steps);
        }
        if (low == high) {
            steps.add(new AnimationStep(
                AnimationType.MARK_SORTED,
                new int[]{low},
                arr.clone()
            ));
        }
        steps.add(new AnimationStep(
            AnimationType.SUBARRAY,
            new int[]{low, high},
            arr.clone()
        ));

    }

    private static int partition(int[] arr, int low, int high, List<AnimationStep> steps) {
        int pivot = arr[high];
        steps.add(new AnimationStep(
            AnimationType.MARK_PIVOT,
            new int[]{high},
            arr.clone()
        ));
        int i = low - 1;
        for (int j = low; j < high; j++) {
            steps.add(new AnimationStep(
                AnimationType.ITERATE,
                new int[]{j},
                arr.clone()
            ));
            steps.add(new AnimationStep(
                AnimationType.COMPARE,
                new int[]{j, high},
                arr.clone()
            ));
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                steps.add(new AnimationStep(
                    AnimationType.SWAP,
                    new int[]{i, j},
                    arr.clone()
                ));
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        steps.add(new AnimationStep(
            AnimationType.SWAP,
            new int[]{i + 1, high},
            arr.clone()
        ));
        return i + 1;
    }


}
