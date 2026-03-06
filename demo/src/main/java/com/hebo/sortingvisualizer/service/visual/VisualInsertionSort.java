package com.hebo.sortingvisualizer.service.visual;

import java.util.ArrayList;
import java.util.List;

import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationType;

public class VisualInsertionSort {
    
    public static List<AnimationStep> insertionSort(int[] array) {
        List<AnimationStep> steps = new ArrayList<>();

        int[] arr = array.clone();
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            steps.add(new AnimationStep(
                AnimationType.ITERATE,
                new int[]{i},
                arr.clone()
            ));
            while (j >= 0 && arr[j] > key) {
                steps.add(new AnimationStep(
                    AnimationType.COMPARE,
                    new int[]{j, j + 1},
                    arr.clone()
                ));
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
            if(i != j + 1) {
                steps.add(new AnimationStep(
                    AnimationType.SHIFT,
                    new int[]{i, j + 1},
                    arr.clone()
                ));
            }
            for(int k = 0; k <= i; k++) {
                steps.add(new AnimationStep(
                    AnimationType.MARK_SORTED,
                    new int[]{k},
                    arr.clone()
                ));
            }
        }
        return steps;
    }
    
}
