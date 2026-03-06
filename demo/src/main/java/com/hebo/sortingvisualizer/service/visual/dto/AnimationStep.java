package com.hebo.sortingvisualizer.service.visual.dto;

public class AnimationStep {
    private AnimationType type;
    private int[] activeIndices;
    private int[] arraySnapshot;

    public AnimationStep(AnimationType type, int[] activeIndices, int[] arraySnapshot) {
        this.type = type;
        this.activeIndices = activeIndices;
        this.arraySnapshot = arraySnapshot;
    }

    public AnimationType getType() { return type; }
    public int[] getActiveIndices() { return activeIndices; }
    public int[] getArraySnapshot() { return arraySnapshot; }
}

