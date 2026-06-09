import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite aqui a base do retângulo: ");
        int base = scanner.nextInt();
        System.out.println("Digite aqui a altura do retângulo: ");
        int altura = scanner.nextInt();
        System.out.printf("fórmula = %s = %s * %s", base * altura, base, altura);
    }
}
