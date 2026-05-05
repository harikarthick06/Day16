package runtimeanalysis;

public class StringConcatenationPerformance {
    public static void main(String[] args) {
        int n = 20000;

        long start = System.nanoTime();
        String str = "";
        for (int i = 0; i < n; i++) {
            str += "Java";
        }
        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            builder.append("Java");
        }
        long builderTime = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < n; i++) {
            buffer.append("Java");
        }
        long bufferTime = System.nanoTime() - start;

        System.out.println("String Time: " + stringTime + " ns");
        System.out.println("StringBuilder Time: " + builderTime + " ns");
        System.out.println("StringBuffer Time: " + bufferTime + " ns");
    }
}
