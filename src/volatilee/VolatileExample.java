package volatilee;

/*
не видит изменение
 */
//public class VolatileExample {
//    static boolean running = true;  // ОБЫЧНАЯ переменная (не volatile)
//
//    public static void main(String[] args) throws InterruptedException {
//        new Thread(() -> {
//            while (running) {  // Может закешировать running=true
//                // Пустая работа
//            }
//            System.out.println("Поток остановлен");
//        }).start();
//
//        Thread.sleep(1000);  // Даём время потоку стартовать
//
//        running = false;  // Пытаемся остановить поток
//        System.out.println("Флаг running установлен в false");
//    }
//}


public class VolatileExample {
    static volatile boolean running = true;  // VOLATILE переменная

    public static void main(String[] args) throws InterruptedException {
        new Thread(() -> {
            while (running) {  // Всегда читает актуальное значение из памяти
                // Пустая работа
            }
            System.out.println("Поток остановлен");
        }).start();

        Thread.sleep(1000);  // Даём время потоку стартовать

        running = false;  // Останавливаем поток
        System.out.println("Флаг running установлен в false");
    }
}