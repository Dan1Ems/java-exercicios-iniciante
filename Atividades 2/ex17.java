import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        System.out.print("Digite outro número: ");
        int numero2 = sc.nextInt();
        int soma = 0;

        for (int i=numero; i >= numero && i <= numero2; i++) {
            if (i % 2 != 0 && i % 3 == 0) {
                soma += i;
            }
        }

        System.out.printf("A soma dos números ímpares e multiplos de 3 é: %d", soma);
    }
}
