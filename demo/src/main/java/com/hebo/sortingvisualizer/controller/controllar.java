package com.hebo.sortingvisualizer.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hebo.sortingvisualizer.service.visual.VisualBubbleSort;
import com.hebo.sortingvisualizer.service.visual.VisualHeapSort;
import com.hebo.sortingvisualizer.service.visual.VisualInsertionSort;
import com.hebo.sortingvisualizer.service.visual.VisualMergeSort;
import com.hebo.sortingvisualizer.service.visual.VisualQuickSort;
import com.hebo.sortingvisualizer.service.visual.VisualSelectionSort;
import com.hebo.sortingvisualizer.service.visual.dto.AnimationStep;

@RestController
@RequestMapping("/api/sort")
@CrossOrigin(origins = "*")
public class controllar {
    
    @PostMapping("/bubble")
    public List<AnimationStep> bubble(@RequestBody int[] array) {
        return VisualBubbleSort.bubbleSort(array);
    }
    
    @PostMapping("/selection")
    public List<AnimationStep> selection(@RequestBody int[] array) {
        return VisualSelectionSort.selectionSort(array);
    }
    
    @PostMapping("/insertion")
    public List<AnimationStep> insertion(@RequestBody int[] array) {
        return VisualInsertionSort.insertionSort(array);
    }
    
    @PostMapping("/merge")
    public List<AnimationStep> merge(@RequestBody int[] array) {
        return VisualMergeSort.mergeSort(array);
    }
    
    @PostMapping("/quick")
    public List<AnimationStep> quick(@RequestBody int[] array) {
        return VisualQuickSort.quickSort(array);
    }
    
    @PostMapping("/heap")
    public List<AnimationStep> heap(@RequestBody int[] array) {
        return VisualHeapSort.heapSort(array);
    }
}
