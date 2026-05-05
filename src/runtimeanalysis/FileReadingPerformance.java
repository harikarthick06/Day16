package runtimeanalysis;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class FileReadingPerformance {
    public static long readUsingFileReader(String filePath) throws IOException {
        long count = 0;

        try (FileReader fileReader = new FileReader(filePath)) {
            while (fileReader.read() != -1) {
                count++;
            }
        }

        return count;
    }

    public static long readUsingInputStreamReader(String filePath) throws IOException {
        long count = 0;

        try (InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(filePath))) {
            while (inputStreamReader.read() != -1) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String filePath = "sample_files/large_text_file.txt";

        try {
            long start = System.nanoTime();
            long fileReaderChars = readUsingFileReader(filePath);
            long fileReaderTime = System.nanoTime() - start;

            start = System.nanoTime();
            long inputStreamChars = readUsingInputStreamReader(filePath);
            long inputStreamTime = System.nanoTime() - start;

            System.out.println("FileReader Characters Read: " + fileReaderChars);
            System.out.println("FileReader Time: " + fileReaderTime + " ns");

            System.out.println("InputStreamReader Characters Read: " + inputStreamChars);
            System.out.println("InputStreamReader Time: " + inputStreamTime + " ns");
        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }
    }
}
