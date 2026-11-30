package lesson_3;

public class Park {

    public class Attraction{
        private String name;
        private String workHours;
        private double price;

        public Attraction (String name, String workHours, double price){
            this.name  = name;
            this.workHours = workHours;
            this.price = price;
        }
        public void infoAttraction(){
            System.out.println("Название аттракциона: " + name);
            System.out.print("Время работы: " + workHours);
            System.out.println("Стоимость: " + price);
        }
    }
}
