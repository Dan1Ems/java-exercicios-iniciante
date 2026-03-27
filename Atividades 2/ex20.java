import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador50 = 0;
        int contador20 = 0;
        int contador10 = 0;
        int contador5 = 0;
        int contador1 = 0;

        System.out.print("Informe o valor de saque: ");
        int saque = sc.nextInt();

        while (saque != 0) {
            if (saque % 50 == 0) {
                saque -= 50;
                contador50 += 1;
            } else if (saque % 20 == 0) {
                saque -= 20;
                contador20 += 1;
            } else if (saque % 10 == 0) {
                saque -= 10;
                contador10 += 1;
            } else if (saque % 5 == 0) {
                saque -= 5;
                contador5 += 1;
            } else if (saque % 1 == 0) {
                saque -= 1;
                contador1 += 1;
            }
        }

        System.out.printf("Notas de 50: %d%n", contador50);
        System.out.printf("Notas de 20: %d%n", contador20);
        System.out.printf("Notas de 10: %d%n", contador10);
        System.out.printf("Notas de 5: %d%n", contador5);
        System.out.printf("Notas de 1: %d%n", contador1);
    }
}
