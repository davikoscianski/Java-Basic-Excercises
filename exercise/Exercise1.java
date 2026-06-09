import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        System.out.println("Enter a name: ");
        String name = scanner.nextLine();

        System.out.println("Enter a Birthday year: ");
        int age = 2026 - scanner.nextInt();
        System.out.printf("Olá %s, você tem %d anos.", name, age);

    }
}
