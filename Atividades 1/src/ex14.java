import java.util.Scanner;

public class ex14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o seu sexo: ");
        String sexo = sc.next();
        System.out.print("Insira a sua altura: ");
        double altura = sc.nextDouble();
        System.out.print("Insira o seu peso: ");
        double peso = sc.nextDouble();
        double IMC = peso / (altura*altura);

        System.out.print("Você está no peso: ");
        if (IMC >= 18.5 && IMC <= 24.99) {
            System.out.println("ideal");
        } else if (IMC > 24.99) {
            System.out.println("Um pouco obeso");
        } else {
            System.out.println("Um pouco magro");
        }
    }
}