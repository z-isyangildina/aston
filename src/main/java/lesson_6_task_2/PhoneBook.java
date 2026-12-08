package lesson_6_task_2;

import java.util.*;

public class PhoneBook {
    private final Map<String, List<String>> book = new HashMap<>();

    public void add(String surname, String phone) {
        book.computeIfAbsent(surname, k -> new ArrayList<>()).add(phone);
    }

    public List<String> get(String surname) {
        return book.getOrDefault(surname, Collections.emptyList());
    }

    public static void main(String[] args) {
        PhoneBook number = new PhoneBook();

        number.add("Иванов", "+7 937 112-33-45");
        number.add("Сергеев", "+7 962 222-33-44");
        number.add("Иванов", "+7 999 333-44-55");

        System.out.println("Иванов: " + number.get("Иванов"));
        System.out.println("Сергеев: " + number.get("Сергеев"));
        System.out.println("Антонов: " + number.get("Антонов"));
    }
}
