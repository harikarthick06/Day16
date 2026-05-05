package sorting;

import java.util.Arrays;

public class CountingSortStudentAges {
    public static int[] countingSort(int[] ages, int minAge, int maxAge) {
        int[] count = new int[maxAge - minAge + 1];

        for (int age : ages) {
            count[age - minAge]++;
        }

        int[] sorted = new int[ages.length];
        int index = 0;

        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                sorted[index++] = i + minAge;
                count[i]--;
            }
        }

        return sorted;
    }

    public static void main(String[] args) {
        int[] ages = {12, 15, 10, 18, 14, 12, 16, 10};
        System.out.println("Before Sorting: " + Arrays.toString(ages));

        int[] sortedAges = countingSort(ages, 10, 18);

        System.out.println("After Sorting:  " + Arrays.toString(sortedAges));
    }
}
