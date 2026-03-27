import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int n1 = sc.nextInt();
        int sucessor = n1 + 1;
        int antecessor = n1 - 1;
        System.out.printf("Antecessor: %d%nSucessor: %d", antecessor, sucessor);
    }
}