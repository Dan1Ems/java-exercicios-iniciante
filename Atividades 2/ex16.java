import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        System.out.print("Digite outro número: ");
        int numero2 = sc.nextInt();
        int numero3 = numero;

        for (int i=1; i<numero2; i++) {
            numero *= numero3;
        }

        System.out.printf("O número %d elevado a %d resulta em: %d", numero3, numero2, numero);
    }
}
