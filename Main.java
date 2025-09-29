package algorithms;

import metrics.PerformanceTracker;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {5, 3, 1, 4, 2};

        PerformanceTracker tracker = new PerformanceTracker();
        InsertionSort sorter = new InsertionSort(tracker);

        System.out.println("Before: " + Arrays.toString(arr));
        sorter.sort(arr);
        System.out.println("After: " + Arrays.toString(arr));

        System.out.println("Metrics: " + tracker.report());
    }
}