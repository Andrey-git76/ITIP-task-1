import java.util.InputMismatchException;
import java.util.Scanner;

// task 1
public class CelsiusToFahrenheit {
    public static int toFahrenheit(int celsius) {
        return celsius * 9 / 5 + 32;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                int celsius = scanner.nextInt();
                int fahrenheit = toFahrenheit(celsius);
                System.out.println(fahrenheit);
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: нужно ввести целое число.");
            }

        }
    }
}
