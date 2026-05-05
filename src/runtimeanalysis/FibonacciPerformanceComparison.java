package runtimeanalysis;

public class FibonacciPerformanceComparison {
    public static long fibonacciRecursive(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static long fibonacciIterative(int n) {
        if (n <= 1) {
            return n;
        }

        long first = 0;
        long second = 1;

        for (int i = 2; i <= n; i++) {
            long sum = first + second;
            first = second;
            second = sum;
        }

        return second;
    }

    public static void main(String[] args) {
        int n = 35;

        long start = System.nanoTime();
        long recursiveResult = fibonacciRecursive(n);
        long recursiveTime = System.nanoTime() - start;

        start = System.nanoTime();
        long iterativeResult = fibonacciIterative(n);
        long iterativeTime = System.nanoTime() - start;

        System.out.println("Recursive Fibonacci Result: " + recursiveResult);
        System.out.println("Recursive Time: " + recursiveTime + " ns");

        System.out.println("Iterative Fibonacci Result: " + iterativeResult);
        System.out.println("Iterative Time: " + iterativeTime + " ns");
    }
}
