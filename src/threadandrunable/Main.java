package threadandrunable;

public class Main {
    public static void main(String[] args) {
//        MyThread myThread = new MyThread();
//        myThread.start();
//
//        Thread thread = new Thread(new MyRunnable());
//        //или же
//        Thread thread2 = new Thread(() -> {
//            System.out.println("Поехали");
//        });
//        thread2.start();
//        thread.start();

        Thread thread = new Thread(() -> {
            System.out.println("Первый поток");
            try {
                Thread.sleep(8000);
            } catch (InterruptedException e) {
                System.out.println("Ошибка " + e.getMessage());
            }
            System.out.println("Первый поток завершил свою работу");
        });

        Thread thread2 = new Thread(() -> {
            System.out.println("Второй поток");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Ошибка " + e.getMessage());
            }
            System.out.println("Второй поток завершил свою работу");
        });

        Thread thread3 = new Thread(() -> {
            System.out.println("Третий поток");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Ошибка " + e.getMessage());
            }
            System.out.println("Третий поток завершил свою работу");
        });

        thread.setUncaughtExceptionHandler((t, e)->{
            System.out.println("Появилась ошибка бро у потока: " + t.getName() + " и ошибка: " + e.getMessage());
        });

        thread.start();
        thread2.start();
        thread3.start();


        try {
            thread.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Ошибка");
        }
        System.out.println("Both threads have finished Main thread resumes.");

    }
}