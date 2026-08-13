package sync.classs;

public class SynchronizedClassExample {
    // Тестируем
    public static void main(String[] args) {
        // Поток 1: блокирует MyClass.class через staticMethod()
        new Thread(() -> SynchronizedClassExample.staticMethod()).start();

        // Поток 2: попытается войти в classBlockMethod() → будет ждать
        new Thread(() -> SynchronizedClassExample.classBlockMethod()).start();

        // Поток 3: вызовет instanceMethod() → НЕ БЛОКИРУЕТСЯ, т.к. это другой монитор (this)
        new Thread(() -> new SynchronizedClassExample().instanceMethod()).start();
    }

    // static synchronized метод
    public static synchronized void staticMethod() {
        System.out.println("Static method started");
        try { Thread.sleep(2000); } catch (Exception e) {}
        System.out.println("Static method finished");
    }

    // synchronized блок на .class
    public static void classBlockMethod() {
        synchronized (SynchronizedClassExample.class) {
            System.out.println("Class block started");
            try { Thread.sleep(2000); } catch (Exception e) {}
            System.out.println("Class block finished");
        }
    }

    // Обычный synchronized метод (не static)
    public synchronized void instanceMethod() {
        System.out.println("Instance method started");
    }
}