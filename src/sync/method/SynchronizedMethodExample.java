package sync.method;

public class SynchronizedMethodExample {
    private int counter = 0;

    // synchronized метод - блокирует весь объект (this)
    public synchronized void increment() {
        System.out.println(Thread.currentThread().getName() + " вошёл в synchronized метод");
        try {
            Thread.sleep(1000); // Имитация долгой работы
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        counter++;
        System.out.println(Thread.currentThread().getName() + " увеличил счётчик до: " + counter);
    }

    public static void main(String[] args) {
        SynchronizedMethodExample example = new SynchronizedMethodExample();

        // Создаём 3 потока, которые будут вызывать synchronized метод
        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                example.increment();
            }).start();
        }
    }
}