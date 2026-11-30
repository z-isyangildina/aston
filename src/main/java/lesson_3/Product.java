package lesson_3;

import java.time.LocalDate;

public class Product {
    private String name;
    private LocalDate date;
    private String manufacturer;
    private String country;
    private String price;
    private String booking_status;


    public Product(String name, LocalDate date, String manufacturer, String country, String price, String booking_status) {
        this.name = name;
        this.date = date;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.booking_status = booking_status;

    }

    public void infoProduct() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + date);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + country);
        System.out.println("Цена: " + price);
        System.out.println("Состояние бронирования: " + booking_status);


    }

    public String toString() {
        return "\n" +"productsArray {" +
                "name='" + name + '\'' +
                ", date=" + date + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", country=" + country + '\'' +
                ", price='" + price + '\'' +
                ", booking_status=" + booking_status +
                '}';

    }

}
