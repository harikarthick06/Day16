package runtimeanalysis;

import java.util.Arrays;

public class SearchPerformanceComparison {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int size = 100000;
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
        }

        int target = size;

        long start = System.nanoTime();
        int linearIndex = linearSearch(arr, target);
        long linearTime = System.nanoTime() - start;

        Arrays.sort(arr);

        start = System.nanoTime();
        int binaryIndex = binarySearch(arr, target);
        long binaryTime = System.nanoTime() - start;

        System.out.println("Linear Search Index: " + linearIndex);
        System.out.println("Linear Search Time: " + linearTime + " ns");

        System.out.println("Binary Search Index: " + binaryIndex);
        System.out.println("Binary Search Time: " + binaryTime + " ns");
    }
}
