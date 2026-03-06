package com.hebo.sortingvisualizer.service.visual;

import java.util.ArrayList;
import java.util.List;

import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationType;

public class VisualMergeSort {


        public static List<AnimationStep> mergeSort(int[] array) {
        List<AnimationStep> steps = new ArrayList<>();
        int[] arr = array.clone();
        mergeSortٍSplitter(arr, 0, arr.length - 1, steps);
        return steps;
    }

        public static void mergeSortٍSplitter(int[] arr,int l , int r, List<AnimationStep> steps) {
        if (l < r) {

            int m = l + (r - l) / 2;
            steps.add(new AnimationStep(
                AnimationType.SUBARRAY,
                new int[]{l, r},
                arr.clone()
            ));
        mergeSortٍSplitter(arr, l, m, steps);
        mergeSortٍSplitter(arr, m + 1, r, steps);
        merge(arr, l, m, r, steps);
        steps.add(new AnimationStep(
            AnimationType.SUBARRAY,
            new int[]{l, r},
            arr.clone()
        ));

    }
        };
        private static void merge(int[] arr, int l, int m, int r, List<AnimationStep> steps) {
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] left = new int[n1];
        int[] right = new int[n2];
        for (int i = 0; i < n1; i++) {
            left[i] = arr[l + i];
        }
        for (int j = 0; j < n2; j++) {
            right[j] = arr[m + 1 + j];
        }
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            steps.add(new AnimationStep(
                AnimationType.COMPARE,
                new int[]{l + i, m + 1 + j},
                arr.clone()
            ));

            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
            steps.add(new AnimationStep(
                AnimationType.OVERWRITE,
                new int[]{k - 1},
                arr.clone()
            ));
        }
        while (i < n1) {
            arr[k++] = left[i++];
            steps.add(new AnimationStep(
                AnimationType.OVERWRITE,
                new int[]{k - 1},
                arr.clone()
            ));
        }
        while (j < n2) {
            arr[k++] = right[j++];
            steps.add(new AnimationStep(
                AnimationType.OVERWRITE,
                new int[]{k - 1},
                arr.clone()
            ));
        }
    
    
        }
    }
