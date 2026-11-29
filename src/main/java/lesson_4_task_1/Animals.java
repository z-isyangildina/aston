package lesson_4_task_1;

public abstract class Animals {
    private static int animalCount = 0;

    protected final String name;
    protected final int runDistance;
    protected final int swimDistance;

    protected Animals(String name, int runDistance, int swimDistance) {
        this.name = name;
        this.runDistance = runDistance;
        this.swimDistance = swimDistance;
        animalCount++;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    public void run(int distance) {
        if (distance < 0) {
            System.out.println(name + " не может пробежать отрицательную дистанцию");
            return;
        }
        if (distance <= runDistance) {
            System.out.println(name + " пробежал " + distance + " м");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м (максимум: " + runDistance + " м)");
        }
    }

    public void swim(int distance) {
        if (distance < 0) {
            System.out.println(name + " не может проплыть отрицательную дистанцию");
            return;
        }
        if (swimDistance <= 0) {
            System.out.println(name + " не умеет плавать");
            return;
        }
        if (distance <= swimDistance) {
            System.out.println(name + " проплыл " + distance + " м");
        } else {
            System.out.println(name + " не смог проплыть " + distance + " м (максимум: " + swimDistance + " м)");
        }
    }
}
