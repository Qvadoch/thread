package problems;

public class Starvation {
    private static volatile int normalProcessed = 0;
    private static volatile int vipProcessed = 0;

    public static void main(String[] args) {
        // Обработчик заявок (отдает приоритет VIP)
        Runnable processor = () -> {
            while (true) {
                boolean processed = false;

                // Сначала обрабатываем VIP
                if (Math.random() < 0.7) { // 70% chance
                    vipProcessed++;
                    processed = true;
                    System.out.println("Обработана VIP-заявка. Всего: " + vipProcessed);
                }
                // Затем обычные (если есть время)
                else {
                    normalProcessed++;
                    System.out.println("Обработана обычная заявка. Всего: " + normalProcessed);
                }

                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        };

        // Запускаем обработчик
        new Thread(processor).start();

        // Мониторинг
        new Thread(() -> {
            while (true) {
                try { Thread.sleep(5000); }
                catch (InterruptedException e) {}

                System.out.println("\n=== Статистика ===");
                System.out.println("VIP: " + vipProcessed);
                System.out.println("Обычные: " + normalProcessed);
                System.out.println("Соотношение: " +
                        (vipProcessed / (double)normalProcessed) + "\n");
            }
        }).start();
    }
}