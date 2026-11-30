package lesson_4_task_2;

interface  Figure {
    double area();
    String fillColor();
    String borderColor();

    default double calculatePerimeter(double... sides) {
        double perimeter = 0;
        for (double side : sides) {
            perimeter += side;
        }
        return perimeter;
    }

    double getPerimeter();

    default void printInfo(String figureName) {
        System.out.println(" Фигура: " + figureName );
        System.out.printf("Периметр: %.2f%n", getPerimeter());
        System.out.printf("Площадь: %.2f%n", area());
        System.out.println("Цвет заливки: " + fillColor());
        System.out.println("Цвет границы: " + borderColor());
        System.out.println();
    }
}
