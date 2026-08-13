package problems;

public class FalseSharing {
    static class Data {
        volatile long x; // Лежит рядом с y в кэш-линии
        volatile long y;
    }
    //здесь используется слово инвалидация(устаревшие данные в кэш-линии(64байт) процессора)
    public static void main(String[] args) {
        Data data = new Data();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) {
                data.x++; // Часто обновляет x
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) {
                data.y++; // Часто обновляет y
            }
        });

        long start = System.currentTimeMillis();
        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {}

        System.out.println("Time: " + (System.currentTimeMillis() - start) + " ms");
    }
}