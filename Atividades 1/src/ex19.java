import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        Double n1 = sc.nextDouble();
        System.out.print("Digite um número: ");
        Double n2 = sc.nextDouble();
        System.out.print("Digite um número: ");
        Double n3 = sc.nextDouble();
    
        if (n1 < n2 && n2 < n3) {
            System.out.printf("Ordem crescente: %.1f, %.1f, %.1f", n1, n2, n3);
        } else if (n2 < n1 && n1 < n3) {
            System.out.printf("Ordem crescente: %.1f, %.1f, %.1f", n2, n1, n3);
        } else if (n3 < n1 && n1 < n2) {
            System.out.printf("Ordem crescente: %.1f, %.1f, %.1f", n3, n1, n2);
        } else if (n3 < n2 && n2 < n1) {
            System.out.printf("Ordem crescente: %.1f, %.1f, %.1f", n3, n2, n1);
        } else if (n1 < n3 && n3 < n2) {
            System.out.printf("Ordem crescente: %.1f, %.1f, %.1f", n1, n3, n2);
        } else if (n2 < n3 && n3 < n1) {
            System.out.printf("Ordem crescente: %.1f, %.1f, %.1f", n2, n3, n1);
        }
    }
}