import java.util.Scanner;

public class ex13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        int fat = 1;

        for (int i=numero; i>=1; i--) {
            fat *= i;
        }

        System.out.printf("O fatorial é: %d", fat);
    }
}
