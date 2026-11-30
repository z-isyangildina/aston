package lesson_3;

import java.time.LocalDate;
import java.util.Arrays;

public class Main {


    public static void main(String[] args) {
        //2.3.1
        Product product = new Product("Стол", LocalDate.of(2026, 11, 22), "Мебельная фабрика", "Россия", "1000", "Подтверждена");

        product.infoProduct();
        System.out.println();

        //2.3.2
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", LocalDate.of(2025, 2, 1), "Samsung Corp.", "Korea", "5599", "true");

        productsArray[1] = new Product("Google Pixel 10 Pro XL", LocalDate.of(2025, 8, 28), "Google", "USA", "90000", "true");

        productsArray[2] = new Product("iPhone 18 Pro", LocalDate.of(2026, 9, 9), "Apple", "Korea", "170000", "true");

        productsArray[3] = new Product("Samsung S26 Ultra", LocalDate.of(2026, 3, 11), "Samsung Corp.", "Korea", "105000", "true");

        productsArray[4] = new Product("Xiaomi 18 Pro Max", LocalDate.of(2026, 9, 23), "Xiaomi", "China", "5599", "true");

        System.out.println(Arrays.toString(productsArray));
        System.out.println();

        //2.3.3
        Park park = new Park();
        Park.Attraction attraction1 = park.new Attraction("Карусель ", " 10:00-22:00 ", 450);
        Park.Attraction attraction2 = park.new Attraction(" Колесо обозрения ", " 10:00-22:00 ", 500);

        attraction1.infoAttraction();
        attraction2.infoAttraction();
    }
}



