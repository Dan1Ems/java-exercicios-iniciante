import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Escolha um número para a multiplicação: ");
        int multi = sc.nextInt();
        for (int i=1; i<=10; i++) {
            System.out.printf("%d x %d: %d%n", i, multi, i * multi);
        }
    }
}
