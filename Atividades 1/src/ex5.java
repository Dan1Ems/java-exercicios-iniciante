import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();
        int idadeDias = idade * 365;
        System.out.printf("Sua idade em dias é: %d", idadeDias);
    }
}