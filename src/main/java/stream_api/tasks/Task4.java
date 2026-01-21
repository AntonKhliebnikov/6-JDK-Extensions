package stream_api.tasks;

import java.util.Arrays;
import java.util.SplittableRandom;

public class Task4 {
    public static void run() {
        int[] numbers = createRandomIntArray();

        countEvenSequential(numbers);
        countEvenParallel(numbers);

        long sequentialTimeNanos = measureNanos(() -> countEvenSequential(numbers));
        long parallelTimeNanos = measureNanos(() -> countEvenParallel(numbers));

        System.out.println("Number of even numbers (sequential stream): " + countEvenSequential(numbers));
        System.out.println("Time (sequential stream): " + toMillis(sequentialTimeNanos) + " ms");

        System.out.println("Number of even numbers (parallel stream): " + countEvenParallel(numbers));
        System.out.println("Time (parallel stream): " + toMillis(parallelTimeNanos) + " ms");
    }

    private static int[] createRandomIntArray() {
        int[] numbers = new int[100000000];
        SplittableRandom random = new SplittableRandom();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt();
        }
        return numbers;
    }

    public static long countEvenSequential(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(number -> number % 2 == 0)
                .count();
    }

    public static long countEvenParallel(int[] numbers) {
        return Arrays.stream(numbers)
                .parallel()
                .filter(number -> number % 2 == 0)
                .count();
    }

    private static long measureNanos(Runnable action) {
        long start = System.nanoTime();
        action.run();
        long end = System.nanoTime();
        return end - start;
    }

    private static long toMillis(long nanos) {
        return nanos / 1_000_000;
    }
}