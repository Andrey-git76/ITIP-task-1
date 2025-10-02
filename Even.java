import java.util.Scanner;

// task 4
public class Even {
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextInt()) {
                int num = scanner.nextInt();
                System.out.println(isEven(num));
            } else {
                System.out.println("Некорректный ввод");
            }
        }
    }
}
