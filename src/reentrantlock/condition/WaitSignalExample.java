package reentrantlock.condition;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class WaitSignalExample {
    public static final Lock lock = new ReentrantLock();
    public static final Condition condition = lock.newCondition();
    static volatile boolean flag = false;



    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            lock.lock();
            try {
                if (!flag){
                    System.out.println("w");
                    condition.await();
                    System.out.println("s");
                }
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            } finally {
                lock.unlock();
            }
        });

        Thread thread2 = new Thread(() -> {
            lock.lock();
            try {
                System.out.println("es");
                flag = !flag;
                System.out.println("Флаг поменялся");
                condition.signal();
            } finally {
                lock.unlock();
            }
        });
        thread.start();
        thread2.start();


    }
}
