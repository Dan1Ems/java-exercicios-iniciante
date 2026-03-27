import java.util.Scanner;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escolha a quantidade: ");
        int qtd = sc.nextInt();
        int numero = 1;
        int fib = 0;

        for (int i = 0; i < qtd; i++) {
            System.out.printf("%d%n", fib);
            fib += numero;
            numero = fib - numero;
        }
    }
}
