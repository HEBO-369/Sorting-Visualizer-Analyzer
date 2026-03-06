package com.hebo.sortingvisualizer.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SimulationController {

    @PostMapping("/simulate")
    public Map<String, List<Map<String, Object>>> simulate(@RequestBody SimulationRequest request) {
        int size = request.getArraySize();
        int runs = request.getNumRuns();
        Map<String, List<Map<String, Object>>> finalResponse = new HashMap<>();
        
        String[] cases = {"Random", "Sorted", "Reverse"};
        String[] algorithms = {"Bubble Sort", "Selection Sort", "Insertion Sort", "Merge Sort", "Quick Sort", "Heap Sort"};

        for (String caseType : cases) {
            List<Map<String, Object>> caseResults = new ArrayList<>();
            for (String algo : algorithms) {
                MetricRecorder compStats = new MetricRecorder();
                MetricRecorder swapStats = new MetricRecorder();
                MetricRecorder timeStats = new MetricRecorder();
                
                for (int i = 0; i < runs; i++) {
                    int[] arr = generateArrayForCase(caseType, size);
                    long[] result = runAlgorithm(algo, arr);
                    compStats.add(result[0]);
                    swapStats.add(result[1]);
                    timeStats.add(result[2]);
                }
                
                Map<String, Object> algoData = new HashMap<>();
                algoData.put("algorithm", algo);
                algoData.put("comparisons", compStats.toMap());
                algoData.put("swaps", swapStats.toMap());
                algoData.put("time", timeStats.toMap());
                caseResults.add(algoData);
            }
            
            finalResponse.put(caseType, caseResults);
        }
        
        return finalResponse;
    }

    private int[] generateArrayForCase(String caseType, int size) {
        switch (caseType) {
            case "Sorted":
                return IntStream.range(0, size).toArray();
            case "Reverse":
                return IntStream.iterate(size - 1, i -> i - 1).limit(size).toArray();
            case "Random":
            default:
                return new Random().ints(size, 1, 100000).toArray();
        }
    }

    private long[] runAlgorithm(String algo, int[] arr) {
        switch (algo) {
            case "Bubble Sort":
                return com.hebo.sortingvisualizer.service.standard.StandardBubbleSort.bubbleSort_sd(arr);
            case "Selection Sort":
                return com.hebo.sortingvisualizer.service.standard.StandardSelectionSort.selectionSort_sd(arr);
            case "Insertion Sort":
                return com.hebo.sortingvisualizer.service.standard.StandardInsertionSort.insertionSort_sd(arr);
            case "Merge Sort":
                return com.hebo.sortingvisualizer.service.standard.StandardMergeSort.mergeSort_sd(arr);
            case "Quick Sort":
                return com.hebo.sortingvisualizer.service.standard.StandardQuickSort.quickSort_sd(arr);
            case "Heap Sort":
                return com.hebo.sortingvisualizer.service.standard.StandardHeapSort.heapSort_sd(arr); 
            default:
                return new long[]{0, 0, 0};
        }
    }
    public static class MetricRecorder {
        private long min = Long.MAX_VALUE;
        private long max = Long.MIN_VALUE;
        private long sum = 0;
        private int count = 0;

        public void add(long value) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
            count++;
        }

        public Map<String, Object> toMap() {
            Map<String, Object> map = new HashMap<>();
            map.put("min",  min);
            map.put("max",  max);
            map.put("avg", (long) sum / count); 
            return map;
        }
    }

    // Request DTO
    public static class SimulationRequest {
        private int arraySize;
        private int numRuns;
        
        public SimulationRequest() {}
        
        public int getArraySize() { return arraySize; }
        public void setArraySize(int arraySize) { this.arraySize = arraySize; }
        
        public int getNumRuns() { return numRuns; }
        public void setNumRuns(int numRuns) { this.numRuns = numRuns; }
    }
}