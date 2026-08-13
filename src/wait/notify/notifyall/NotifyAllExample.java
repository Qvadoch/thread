package wait.notify.notifyall;

public class NotifyAllExample {
    public static void main(String[] args) {
        Object lock = new Object();

        // Поток 1 ждёт
        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Поток 1 ждёт...");
                    lock.wait();
                    Thread.sleep(3000);
                    System.out.println("Поток 1 пробудился!");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Поток 2 тоже ждёт
        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Поток 2 ждёт...");
                    lock.wait();
                    System.out.println("Поток 2 пробудился!");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        t1.start();
        t2.start();

        try {
            Thread.sleep(1000); // Даём время потокам встать в wait
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        synchronized (lock) {
            lock.notifyAll(); // Пробуждаются оба потока!
        }
    }
}