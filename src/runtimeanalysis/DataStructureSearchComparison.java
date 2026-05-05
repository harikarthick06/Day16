package runtimeanalysis;

import java.util.HashSet;
import java.util.TreeSet;

public class DataStructureSearchComparison {
    public static boolean searchInArray(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int size = 100000;
        int target = size;

        int[] arr = new int[size];
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();

        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
            hashSet.add(i + 1);
            treeSet.add(i + 1);
        }

        long start = System.nanoTime();
        boolean arrayFound = searchInArray(arr, target);
        long arrayTime = System.nanoTime() - start;

        start = System.nanoTime();
        boolean hashSetFound = hashSet.contains(target);
        long hashSetTime = System.nanoTime() - start;

        start = System.nanoTime();
        boolean treeSetFound = treeSet.contains(target);
        long treeSetTime = System.nanoTime() - start;

        System.out.println("Array Search Found: " + arrayFound);
        System.out.println("Array Search Time: " + arrayTime + " ns");

        System.out.println("HashSet Search Found: " + hashSetFound);
        System.out.println("HashSet Search Time: " + hashSetTime + " ns");

        System.out.println("TreeSet Search Found: " + treeSetFound);
        System.out.println("TreeSet Search Time: " + treeSetTime + " ns");
    }
}
