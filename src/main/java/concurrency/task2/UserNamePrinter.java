package concurrency.task2;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.*;

public class UserNamePrinter {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<String> names = List.of(
                "Anton", "Polya", "Kris", "Max", "Karina"
        );

        int index = readIndexFromConsole(names.size());

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<String> userLookupTask = () -> {
            Thread.sleep(5000);
            return names.get(index);
        };

        Future<String> futureResult = executorService.submit(userLookupTask);

        Thread loadingDaemon = new Thread(() -> {
           while (!futureResult.isDone()) {
               System.out.print(".");
               try {
                   Thread.sleep(300);
               } catch (InterruptedException e) {
                   Thread.currentThread().interrupt();
                   return;
               }
           }
        });

        loadingDaemon.setDaemon(true);
        loadingDaemon.start();

        String userName = futureResult.get();
        executorService.shutdown();
        System.out.println();
        System.out.println("User name is: " + userName);

    }

    private static int readIndexFromConsole(int size) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Enter user number (from 0 to " + (size - 1) + "): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Error: You must enter an integer");
                    scanner.nextLine();
                    continue;
                }

                int index = scanner.nextInt();
                if (index < 0 || index >= size) {
                    System.out.println("Error: Number out of range");
                    continue;
                }

                return index;
            }
        }
    }
}