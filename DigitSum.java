import java.util.InputMismatchException;
import java.util.Scanner;

// task 3
public class DigitSum {
    public static int digitSum(int number) {
        number = Math.abs(number); 
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                int result = digitSum(input);
                System.out.println(result);
            } else {
                System.out.println("Ошибка: введено не целое число.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: некорректный ввод.");
        }
    }
}
