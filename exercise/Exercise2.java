import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = scanner.nextInt();
        System.out.printf("fórmula: %s = %s * %s", num*num, num, num);
    }
}
