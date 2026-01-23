package concurrency.task1;

public class LetterPrinter {
    private static final Object monitor = new Object();
    private static int nextLetterTurn = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread threadA = new Thread(createLatterTask("A", 0));
        Thread threadB = new Thread(createLatterTask("B", 1));
        Thread threadC = new Thread(createLatterTask("C", 2));

        threadA.start();
        threadB.start();
        threadC.start();

        threadA.join();
        threadB.join();
        threadC.join();
    }

    private static Runnable createLatterTask(String letter, int myTurn) {
        return () -> {
            for (int i = 0; i < 5; i++) {
                synchronized (monitor) {
                    while (nextLetterTurn != myTurn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.print(letter);
                    nextLetterTurn = (nextLetterTurn + 1) % 3;
                    monitor.notifyAll();
                }
            }
        };
    }
}