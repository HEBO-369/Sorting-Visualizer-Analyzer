package com.hebo.sortingvisualizer.service.visual;

import java.util.ArrayList;
import java.util.List;

import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationType;

public class VisualBubbleSort {
    
public static List<AnimationStep> bubbleSort(int[] array) {
        List<AnimationStep> steps = new ArrayList<>();
        int[] arr = array.clone();
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                    steps.add(new AnimationStep(
                    AnimationType.COMPARE, 
                    new int[]{j, j + 1}, 
                    arr.clone() 
                ));
                    if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    steps.add(new AnimationStep(
                        AnimationType.SWAP,
                        new int[]{j, j + 1},
                        arr.clone()
                    ));
                }
            }
            steps.add(new AnimationStep(
                AnimationType.MARK_SORTED,
                new int[]{n - i - 1},
                arr.clone()
            ));
        }
        steps.add(new AnimationStep(
            AnimationType.MARK_SORTED,
            new int[]{0},
            arr.clone()
        ));
        return steps;
    }
    
}
