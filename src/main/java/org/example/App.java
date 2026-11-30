package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        printThreeWords();
        //checkSumSign();
        //printColor();
        //compareNumbers();
        //compareNumbersTrueFalse();
        //positiveOrNegativeNumbers();
        //positiveOrNegativeNumbersTrueFalse();
        //passingStringAndNumber("Привет!", 5);

        //leapYear(2028);
        //System.out.println(leapYear(2028));

        //arrayReplacement();
        //populatingAnArray();
        //arrayCycle();
        //arrayFillingTheDiagonals();
        //rotateArray(5, 7);

    }

    public static void printThreeWords() {

        System.out.println("Orange" + "\n" + "Banana " + "\n" + "Apple");
    }

    public static void checkSumSign() {
        int a = 3;
        int b = 1;
        int c = a + b;
        if (c >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");

        }
    }

    public static void printColor() {
        int value = 101;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else if (value > 100) {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 1;
        int b = 8;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");

        }
    }

    public static void compareNumbersTrueFalse() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое целое число: ");
        int a = scanner.nextInt();
        System.out.print("Введите второе целое число: ");
        int b = scanner.nextInt();
        int c = a + b;
        if (c >= 10 && c <= 20) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }

    public static void positiveOrNegativeNumbers() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int a = scanner.nextInt();

        if (a >= 0) {
            System.out.println("Положительное число");
        } else {
            System.out.println("Отрицательное число");
        }
    }

    public static void positiveOrNegativeNumbersTrueFalse() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int a = scanner.nextInt();

        if (a >= 0) {
            System.out.println("false");
        } else {
            System.out.println("true");
        }
    }

    public static void passingStringAndNumber(String string, int number) {

        for (int i = 0; i < number; i++) {
            System.out.println(string);

        }
    }

    public static boolean leapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

    }

    public static void arrayReplacement() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
        }

        System.out.println(Arrays.toString(arr));
    }


    public static void populatingAnArray() {
        int [] nums = new int[100];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i + 1;
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void arrayCycle() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] = arr[i] * 2;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    public static void arrayFillingTheDiagonals() {
        int[][] nums = new int[5][5];

        for (int i = 0; i < nums.length; i++) {
            nums[i][i] = 1;
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                System.out.print(nums[i][j] + " ");
            }
            System.out.println();
        }

    }


    public static int [] rotateArray(int len, int initialValue) {

        int [] array = new int[len];
        Arrays.fill(array,initialValue);
        System.out.println(Arrays.toString(array));
        return array;

    }

}




