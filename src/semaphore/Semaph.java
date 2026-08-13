package semaphore;

import java.io.File;
import java.util.concurrent.Semaphore;

public class Semaph {
    private static final Semaphore semaphore = new Semaphore(3);

    public static void main(String[] args) {
        // Создаём все потоки заранее
        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {
            final int threadNum = i + 1;
            threads[i] = new Thread(() -> {
                try {
                    semaphore.acquire();
                    System.out.println("Запрос-" + threadNum + " начал работу.");

                    try {
                        Thread.sleep(2000); // Имитация работы
                    } finally {
                        System.out.println("Запрос-" + threadNum + " завершил работу.");
                        semaphore.release();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Восстанавливаем флаг прерывания
                    System.out.println("Запрос-" + threadNum + " был прерван!");
                }
            }, "Запрос-" + threadNum);
        }

        // Запускаем все потоки
        for (Thread t : threads) {
            t.start();
        }

        // Ждём завершения всех потоков
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}