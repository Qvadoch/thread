package wait.notify.notifyall;

public class StaticSyncExample {
    public static synchronized void doWait() {
        try {
            System.out.println(Thread.currentThread().getName() + " ждёт...");
            StaticSyncExample.class.wait(); // Ждём на Class-объекте
            System.out.println(Thread.currentThread().getName() + " разбужен!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static synchronized void doNotifyAll() {
        StaticSyncExample.class.notifyAll(); // Будим всех, кто ждёт на Class
        System.out.println("notifyAll() вызван!");
    }

    public static void main(String[] args) {
        // Два потока ждут
        new Thread(StaticSyncExample::doWait, "Поток 1").start();
        new Thread(StaticSyncExample::doWait, "Поток 2").start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Будим все потоки
        new Thread(StaticSyncExample::doNotifyAll, "Поток-будильник").start();
    }
}
