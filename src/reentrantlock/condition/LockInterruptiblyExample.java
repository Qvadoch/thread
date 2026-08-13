package reentrantlock.condition;

import java.util.concurrent.locks.ReentrantLock;

public class LockInterruptiblyExample {
    private static final ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {
        // Поток 1 захватывает блокировку на 3 секунды
        Thread holderThread = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("Поток 1 получил блокировку и держит её 3 секунды");
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
                System.out.println("Поток 1 освободил блокировку");
            }
        });

        // Поток 2 пытается получить блокировку через lockInterruptibly()
        Thread waitingThread = new Thread(() -> {
            try {
                System.out.println("Поток 2 пытается получить блокировку через lockInterruptibly()");
                lock.lockInterruptibly(); // Может быть прерван!
                try {
                    System.out.println("Поток 2 получил блокировку");
                } finally {
                    lock.unlock();
                    System.out.println("Поток 2 освободил блокировку");
                }
            } catch (InterruptedException e) {
                System.out.println("Поток 2 был прерван во время ожидания блокировки!");
            }
        });

        holderThread.start();
        Thread.sleep(100); // Даем время holderThread взять блокировку
        waitingThread.start();

        // Прерываем waitingThread через 1 секунду
        Thread.sleep(1000);
        waitingThread.interrupt();
    }
}
