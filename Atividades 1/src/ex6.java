import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o seu salário: ");
        double salario = sc.nextDouble();
        double salarioAumento = (salario * 15/100) + salario;
        System.out.printf("Seu salário com aumento de 15 por cento é: %.2f", salarioAumento);
    }
}