import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n1 = sc.nextInt();
        System.out.print("Digite um número: ");
        int n2 = sc.nextInt();

        if (n1 > 0 && n2 > 0) {
            System.out.printf("A multiplicação entre os dois números é: %d", n1 * n2);
        } else {
            System.out.printf("A soma entre os dois números é: %d", n1 + n2);
        }
    }
}