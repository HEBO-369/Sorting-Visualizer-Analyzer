package com.hebo.sortingvisualizer.service.visual;

import java.util.ArrayList;
import java.util.List;

import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationType;

public class VisualSelectionSort {
    
public static List<AnimationStep> selectionSort(int[] array) {
        List<AnimationStep> steps = new ArrayList<>();
        int[] arr = array.clone();
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            steps.add(new AnimationStep(
                AnimationType.ITERATE,
                new int[]{i},
                arr.clone()
            ));
            for (int j = i + 1; j < n; j++) {
                steps.add(new AnimationStep(
                    AnimationType.COMPARE,
                    new int[]{j, min_idx},
                    arr.clone()
                ));
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                    steps.add(new AnimationStep(
                        AnimationType.MARK_MIN,
                        new int[]{min_idx},
                        arr.clone()
                    ));
                }
            }
            int temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
            steps.add(new AnimationStep(
                AnimationType.SWAP,
                new int[]{i, min_idx},
                arr.clone()
            ));
            
        }
        steps.add(new AnimationStep(
            AnimationType.MARK_SORTED,
            new int[]{n - 1},
            arr.clone()
        ));

        return steps;
    }
    
}
