package concurrency.task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class ListSizePrinter {

    public static void main(String[] args) throws InterruptedException {
        List<Integer> numbers = Collections.synchronizedList(new ArrayList<>());

        Thread thread1 = new Thread(createFillTask(numbers, 10000));
        Thread thread2 = new Thread(createFillTask(numbers, 10000));

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Collection size: " + numbers.size());
    }

    private static Runnable createFillTask(List<Integer> numbers, int count) {
        return () -> {
            for (int i = 0; i < count; i++) {
                int value = ThreadLocalRandom.current().nextInt(1, 1000000);
                numbers.add(value);
            }
        };
    }
}
