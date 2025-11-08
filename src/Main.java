import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Задание 3
        System.out.println("=== Задание 3 ===");
        int[] numbers = {2, 5, 8, 13, 21}; // Инициализация массива
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        double average = (double) sum / numbers.length;
        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Сумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + average);

        // Задание 4
        System.out.println("\n=== Задание 4 ===");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] userArray = new int[size];

        // Ввод элементов с помощью while
        System.out.println("Введите элементы массива:");
        int i = 0;
        while (i < size) {
            userArray[i] = scanner.nextInt();
            i++;
        }

        // Сумма и поиск min/max с помощью do-while
        int sumUser = 0;
        int min = userArray[0];
        int max = userArray[0];
        int j = 0;

        do {
            sumUser += userArray[j];
            if (userArray[j] < min) min = userArray[j];
            if (userArray[j] > max) max = userArray[j];
            j++;
        } while (j < userArray.length);

        System.out.println("Сумма элементов: " + sumUser);
        System.out.println("Минимальный элемент: " + min);
        System.out.println("Максимальный элемент: " + max);

        // Задание 5
        System.out.println("\n=== Задание 5 ===");
        System.out.println("Аргументы командной строки:");
        for (int k = 0; k < args.length; k++) {
            System.out.println("Аргумент " + k + ": " + args[k]);
        }

        // Задание 6
        System.out.println("\n=== Задание 6 ===");
        System.out.println("Первые 10 чисел гармонического ряда:");
        for (int m = 1; m <= 10; m++) {
            System.out.printf("H(%d) = %.4f%n", m, 1.0 / m);
        }

        // Задание 7
        System.out.println("\n=== Задание 7 ===");
        System.out.print("Введите число для вычисления факториала: ");
        int number = scanner.nextInt();
        long factorial = calculateFactorial(number);
        System.out.printf("Факториал %d = %d%n", number, factorial);

        scanner.close();
    }

    // Метод для вычисления факториала
    public static long calculateFactorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
