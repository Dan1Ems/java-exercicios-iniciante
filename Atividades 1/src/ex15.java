import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n1 = sc.nextInt();

        if (n1 % 3 == 0 && n1 % 5 == 0) {
            System.out.println("O número é divisivel por 3 e 5");
        } else {
            System.out.println("O número não é divisível por 3 e 5");
        }
    }
}