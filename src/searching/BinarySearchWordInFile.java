package searching;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BinarySearchWordInFile {
    public static String[] readWordsFromFile(String filePath) {
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                content.append(line.toLowerCase().replaceAll("[^a-zA-Z ]", "")).append(" ");
            }

            return content.toString().trim().split("\\s+");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new String[0];
        }
    }

    public static void quickSort(String[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);

            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(String[] arr, int low, int high) {
        String pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) <= 0) {
                i++;
                String temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        String temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static int binarySearch(String[] words, String targetWord) {
        targetWord = targetWord.toLowerCase();

        int left = 0;
        int right = words.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            int compare = words[mid].compareTo(targetWord);

            if (compare == 0) {
                return mid;
            } else if (compare < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        String filePath = "sample_files/large_text_file.txt";
        String targetWord = "java";

        String[] words = readWordsFromFile(filePath);

        quickSort(words, 0, words.length - 1);
        int index = binarySearch(words, targetWord);

        if (index != -1) {
            System.out.println("Word found at sorted index: " + index);
        } else {
            System.out.println("Word not found.");
        }
    }
}
