package lesson_4_task_2;

public class Main {
    public static void main(String[] args) {
        Figure circle = new Circle(5.0, "Красный", "Черный");
        Figure rectangle = new Rectangle(8.0, 6.0, "Синий", "Черный");
        Figure triangle = new Triangle(3.0, 3.0, 5.0, "Зеленый", "Черный");

        circle.printInfo("Круг");
        rectangle.printInfo("Прямоугольник");
        triangle.printInfo("Треугольник");

    }
}
