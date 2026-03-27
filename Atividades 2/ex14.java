import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("-----------------");
            System.out.print("Insira seu nome: ");
            String nome = sc.next();
            System.out.print("Insira sua idade: ");
            int idade = sc.nextInt();
            System.out.print("Insira seu salário: ");
            double salario = sc.nextDouble();
            if (nome != "" && idade < 150 && idade > 0 && salario > 0) {
                break;
            }
        }
        System.out.println("Done");
    }
}
