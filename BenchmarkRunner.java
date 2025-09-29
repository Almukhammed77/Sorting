package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000};
        Random rand = new Random();

        for (int size : sizes) {
            int[] arr = rand.ints(size, 0, 10000).toArray();

            PerformanceTracker tracker = new PerformanceTracker();
            InsertionSort sorter = new InsertionSort(tracker);

            tracker.reset();
            long start = System.nanoTime();
            sorter.sort(Arrays.copyOf(arr, arr.length));
            long end = System.nanoTime();

            System.out.printf("Size: %d, Time: %.3f ms, %s%n",
                    size, (end - start) / 1e6, tracker.report());
        }
    }
}