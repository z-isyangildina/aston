package lesson_4_task_1;

public class Main {
    public static void main(String[] args) {
        Dog dogBobik = new Dog("Бобик");
        Cat catMurzik = new Cat("Мурзик");

        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(10);
        dogBobik.swim(15);

        catMurzik.run(150);
        catMurzik.run(250);
        catMurzik.swim(10);

        System.out.println("\nСоздано животных: " + Animals.getAnimalCount());
        System.out.println("Создано собак: " + Dog.getDogCount());
        System.out.println("Создано котов: " + Cat.getCatCount());

    }
}
