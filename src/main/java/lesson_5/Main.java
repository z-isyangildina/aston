package lesson_5;

public class Main {
    public static void main(String[] args) {
        String[][] myArray = {
                {"1", "1", "1", "1"},
                {"2", "2", "2", "2"},
                {"3", "3", "3", "3"},
                {"4", "4", "4", "4"}
        };
        try {
            int result = arraySize(myArray);
            System.out.println("Сумма элементов массива: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера массива: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }

        try {
            int[] numbers = {1, 2, 3, 4};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка выхода за границы массива: " + e.getMessage());
        }
    }

    public static int arraySize(String[][] myArray) {
        if (myArray.length != 4) {
            throw new MyArraySizeException("Массив олжен иметь 4 строки");
        }
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i].length != 4) {
                throw new MyArraySizeException("Массив должен иметь 4 столбца");
            }
        }
        System.out.println("Размер массива корректный: 4x4");

        int sum = 0;

        for (int i = 0; i < myArray.length; i++) {
            for (int j = 0; j < myArray[i].length; j++) {

                try {
                    sum += Integer.parseInt(myArray[i][j]);

                } catch (NumberFormatException e) {

                    throw new MyArrayDataException(
                            "Ошибка в ячейке [" + i + "][" + j + "]. Некорректное значение: " + myArray[i][j]
                    );
                }
            }
        }
        return sum;
    }
}
