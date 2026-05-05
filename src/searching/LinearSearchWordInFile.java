package searching;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LinearSearchWordInFile {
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

    public static int linearSearch(String[] words, String targetWord) {
        targetWord = targetWord.toLowerCase();

        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(targetWord)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        String filePath = "sample_files/large_text_file.txt";
        String targetWord = "java";

        String[] words = readWordsFromFile(filePath);
        int index = linearSearch(words, targetWord);

        if (index != -1) {
            System.out.println("Word found at index: " + index);
        } else {
            System.out.println("Word not found.");
        }
    }
}
