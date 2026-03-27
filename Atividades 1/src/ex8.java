import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Insira seus dias trabalhados: ");
        int dias = sc.nextInt();
        System.out.print("Insira o seu ganho diário: ");
        double ganho = sc.nextInt();
        double ganhoTotal = dias * ganho;
        System.out.printf("O seu salário é: %.2f", ganhoTotal);
    }
}