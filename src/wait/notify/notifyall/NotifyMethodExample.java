package wait.notify.notifyall;

public class NotifyMethodExample {
    public synchronized void doWait() {
        try {
            System.out.println(Thread.currentThread().getName() + " ждёт...");
            wait(); // Ждём на this (так как метод synchronized)
            System.out.println(Thread.currentThread().getName() + " разбужен!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void doNotifyAll() {
        notifyAll(); // Будим всех, кто ждёт на this
        System.out.println("notifyAll() вызван!");
    }

    public static void main(String[] args) {
        NotifyMethodExample example = new NotifyMethodExample();

        // Два потока ждут
        new Thread(example::doWait, "Поток 1").start();
        new Thread(example::doWait, "Поток 2").start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Будим все потоки
        new Thread(example::doNotifyAll, "Поток-будильник").start();
    }
}