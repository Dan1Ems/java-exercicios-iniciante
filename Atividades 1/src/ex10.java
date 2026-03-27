import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o seu peso: ");
        double peso = sc.nextDouble();
        double pesoLibras = peso * 2.20462262;
        System.out.printf("O seu peso em libras é: %.2f", pesoLibras);
    }
}