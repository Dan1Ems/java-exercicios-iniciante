import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = -1;
        int numero2 = 0;

        System.out.println("Digite [0] para interromper o sistema");
        while (numero != 0) {
            System.out.print("Digite um número: ");
            numero = sc.nextInt();
            if (numero > numero2) {
                numero2 = numero;
            }
        }

        System.out.printf("O maior número é: %d", numero2);
    }
}
