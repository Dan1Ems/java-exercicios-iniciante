import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o seu salário: ");
        double salario = sc.nextDouble();
        double salarioAumento10 = (salario * 10/100) + salario;
        double salarioAumento5 = (salario * 5/100) + salario;
        
        if (salario < 1000) {
            System.out.printf("Seu salário com um aumento de 10 por cento é: %.2f", salarioAumento10);
        } else {
            System.out.printf("Seu salário com um aumento de 5 por cento é: %.2f", salarioAumento5);
        }
    }
}