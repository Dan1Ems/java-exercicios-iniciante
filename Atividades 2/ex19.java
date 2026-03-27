import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escolha um número: ");
        int numero = sc.nextInt();
        String sequencia = "";

        while (numero != 1) {
            if (numero % 2 == 0) {
                numero /= 2;
            } else {
                numero = numero * 3 + 1;
            }

            sequencia += numero + " | ";
        }

        System.out.printf("Sequência: %s", sequencia);
    }
}
