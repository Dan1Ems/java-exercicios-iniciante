import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        System.out.println("Número: " + n);
        System.out.println("Dobro: " + (n * 2));
        System.out.println("Triplo: " + (n * 3));
        System.out.println("Quadruplo: " + (n * 4));

    }
}