package sync.block;

public class SynchronizedBlockExample {
    private int counter = 0;
    private final Object lock = new Object(); // Объект для блокировки

    public void increment() {
        // Несинхронизированная часть (может выполняться параллельно)
        System.out.println(Thread.currentThread().getName() + " выполняет подготовку");

        // synchronized блок - блокирует только указанный объект (lock)
        synchronized (lock) {
            System.out.println(Thread.currentThread().getName() + " вошёл в synchronized блок");
            try {
                Thread.sleep(1000); // Имитация долгой работы
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            counter++;
            System.out.println(Thread.currentThread().getName() + " увеличил счётчик до: " + counter);
        }

        // После блока снова можно работать параллельно
        System.out.println(Thread.currentThread().getName() + " завершает работу");
    }

    public static void main(String[] args) {
        SynchronizedBlockExample example = new SynchronizedBlockExample();

        // Создаём 3 потока
        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                example.increment();
            }).start();
        }
    }
}