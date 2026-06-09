import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite aqui uma idade: ");
        int idade1 = scanner.nextInt();
        System.out.println("Digite aqui outra idade: ");
        int idade2 = scanner.nextInt();
        int resultado = Math.abs(idade1 - idade2);
        System.out.printf("A diferença de idade entre vocês é de %s anos", resultado);
    }
}
