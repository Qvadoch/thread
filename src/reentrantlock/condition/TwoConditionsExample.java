package reentrantlock.condition;

import java.util.concurrent.locks.*;

public class TwoConditionsExample {
    private final Lock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();  // Очередь "не пусто"
    private final Condition notFull = lock.newCondition();   // Очередь "не полно"

    private int count = 0;
    private final int MAX = 5;

    public void produce() throws InterruptedException {
        lock.lock();
        try {
            while (count == MAX) {
                System.out.println("Производитель ждёт - очередь полная");
                notFull.await();  // Ждём, пока не освободится место
            }
            count++;
            System.out.println("Произведено 1, всего: " + count);
            notEmpty.signal();  // Сигнал потребителям, что появился элемент
        } finally {
            lock.unlock();
        }
    }

    public void consume() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                System.out.println("Потребитель ждёт - очередь пустая");
                notEmpty.await();  // Ждём, пока не появится элемент
            }
            count--;
            System.out.println("Потреблено 1, всего: " + count);
            notFull.signal();  // Сигнал производителям, что появилось место
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        TwoConditionsExample example = new TwoConditionsExample();

        // Производитель
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    example.produce();
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // Потребитель
        new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    example.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}