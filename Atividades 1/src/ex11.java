import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n1 = sc.nextInt();
        System.out.print("Digite um número: ");
        int n2 = sc.nextInt();

        System.out.print("O maior número é: ");
        if (n1 > n2) {
            System.out.println(n1);
        } else {
            System.out.println(n2);
        }
        
    }
}