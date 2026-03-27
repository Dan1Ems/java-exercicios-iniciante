import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira a sua altura: ");
        double altura = sc.nextDouble();
        System.out.print("Insira o seu peso: ");
        double peso = sc.nextDouble();
        double IMC = peso / (altura*altura);
        System.out.printf("O seu IMC é: %.2f", IMC);
    }
}