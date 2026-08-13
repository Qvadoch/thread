package reentrantlock.condition;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class TryLockExample {
    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {
        // Поток 1 получит блокировку и будет держать её 2 секунды
        new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Поток 1 получил блокировку");
                Thread.sleep(2000); // Держим блокировку 2 секунды
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
                System.out.println("Поток 1 освободил блокировку");
            }
        }).start();

        // Поток 2 попытается получить блокировку через tryLock()
        new Thread(() -> {
            try {
                Thread.sleep(500); // Даем время потоку 1 взять блокировку

                // Пытаемся получить блокировку в течение 1 секунды
                boolean acquired = lock.tryLock(3, TimeUnit.SECONDS);
                if (acquired) {
                    try {
                        System.out.println("Блокировка получена за 1 секунду");
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println("Не удалось получить блокировку за 1 секунду");
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}