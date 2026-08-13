package problems;

public class Livelock {
    static class Robot {
        private String name;
        private boolean movingRight = true;

        public Robot(String name) {
            this.name = name;
        }

        public void move(Robot other) {
            while (true) {
                if (movingRight) {
                    System.out.println(name + ": Двигаюсь вправо");
                } else {
                    System.out.println(name + ": Двигаюсь влево");
                }

                // Если второй робот движется так же - меняем направление
                if (other.movingRight == this.movingRight) {
                    System.out.println(name + ": Ой, меняю направление!");
                    movingRight = !movingRight;
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                }
            }
        }
    }

    public static void main(String[] args) {
        final Robot robot1 = new Robot("Робот-1");
        final Robot robot2 = new Robot("Робот-2");

        new Thread(() -> robot1.move(robot2)).start();
        new Thread(() -> robot2.move(robot1)).start();
    }
}