import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite outro número: ");
        double n2 = sc.nextDouble();
        System.out.print("Digite outro número: ");
        double n3 = sc.nextDouble();
        double mediap = ((n1 * 2) + (n2 * 3) + (n3 * 5)) / 10;
        System.out.printf("Média ponderada: %.2f", mediap);
    }
}