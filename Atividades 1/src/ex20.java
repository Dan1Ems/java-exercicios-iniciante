import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.print("Você é ");
        if (idade >= 18) {
            System.out.println("adulto");
        } else if (idade <= 17 && idade >= 14) {
            System.out.println("juvenil");
        } else if (idade <= 13 && idade >= 10) {
            System.out.println("infantil");
        } else {
            System.out.println("mirim");
        }
    }
}