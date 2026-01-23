package concurrency.task4;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public class Race {
    private static final AtomicLong raceStartTime = new AtomicLong(0);

    public static void main(String[] args) throws InterruptedException {
        int carsCount = 10;
        CountDownLatch preparationLatch = new CountDownLatch(carsCount);
        CyclicBarrier startBarrier = new CyclicBarrier(carsCount, () -> {
            raceStartTime.set(System.nanoTime());
            System.out.println("\n=== START OF THE RACE!!! ===\n");
        });

        Semaphore tunnelSemaphore = new Semaphore(3);
        CountDownLatch finishLatch = new CountDownLatch(carsCount);
        Map<String, Long> raceResults = new ConcurrentHashMap<>();
        List<Thread> carThreads = new ArrayList<>();
        for (int i = 1; i <= carsCount; i++) {
            String carName = "Car-" + i;
            Thread carThread = new Thread(
                    new Car(
                            carName,
                            preparationLatch,
                            startBarrier,
                            tunnelSemaphore,
                            finishLatch,
                            raceResults
                    ),
                    carName
            );
            carThreads.add(carThread);
        }
        System.out.println("=== RACE ===\n");

        for (Thread thread : carThreads) {
            thread.start();
        }

        finishLatch.await();
        printResults(raceResults);
    }

    private static void printResults(Map<String, Long> raceResults) {
        List<Map.Entry<String, Long>> sorted = new ArrayList<>(raceResults.entrySet());
        sorted.sort(Comparator.comparingLong(Map.Entry::getValue));

        System.out.println("\n=== RESULTS ===");
        int place = 1;
        for (Map.Entry<String, Long> entry : sorted) {
            double seconds = entry.getValue() / 1_000_000_000.0;
            System.out.printf("%2d) %s -> %.3f sec%n", place++, entry.getKey(), seconds);
        }
    }

    private static class Car implements Runnable {
        private final String name;
        private final CountDownLatch preparationLatch;
        private final CyclicBarrier startBarrier;
        private final Semaphore tunnelSemaphore;
        private final CountDownLatch finishLatch;
        private final Map<String, Long> raceResults;

        public Car(
                String name,
                CountDownLatch preparationLatch,
                CyclicBarrier startBarrier,
                Semaphore tunnelSemaphore,
                CountDownLatch finishLatch,
                Map<String, Long> raceResults) {
            this.name = name;
            this.preparationLatch = preparationLatch;
            this.startBarrier = startBarrier;
            this.tunnelSemaphore = tunnelSemaphore;
            this.finishLatch = finishLatch;
            this.raceResults = raceResults;
        }

        @Override
        public void run() {
            try {
                prepare();
                preparationLatch.countDown();
                startBarrier.await();
                driveRoad("first section of a regular road");
                driveTunnel();
                driveRoad("second section of a regular road");
                long totalRaceTime = System.nanoTime() - raceStartTime.get();
                raceResults.put(name, totalRaceTime);

            } catch (InterruptedException | BrokenBarrierException e) {
                throw new RuntimeException(e);
            } finally {
                finishLatch.countDown();
            }

        }

        private void prepare() throws InterruptedException {
            int preparationMs = randomMs(500, 2500);
            System.out.println(name + " getting ready for the race: " + preparationMs + " ms");
            Thread.sleep(preparationMs);
            System.out.println(name + " ready for the race!");
        }

        private void driveRoad(String roadName) throws InterruptedException {
            int roadMs = randomMs(800, 2500);
            System.out.println(name + " driving along the " + roadName + ": " + roadMs + " ms");
            Thread.sleep(roadMs);
        }

        private void driveTunnel() throws InterruptedException {
            System.out.println(name + " has arrived at the tunnel and is awaiting permission to enter...");
            tunnelSemaphore.acquire();
            try {
                int tunnelMs = randomMs(800, 3000);
                System.out.println(name + " moves in the tunnel: " + tunnelMs + " ms (places occupied: " +
                        (3 - tunnelSemaphore.availablePermits()) + "/3)");
                Thread.sleep(tunnelMs);
            } finally {
                tunnelSemaphore.release();
                System.out.println(name + " exited the tunnel");
            }
        }

        private int randomMs(int minInclusive, int maxInclusive) {
            return ThreadLocalRandom.current().nextInt(minInclusive, maxInclusive + 1);
        }
    }
}