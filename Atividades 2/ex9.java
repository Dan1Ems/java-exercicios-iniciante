import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = -1;
        int contador = 0;
        int valor = 0;

        System.out.println("Digite [0] para interromper o programa");
        while (numero != 0) {
            System.out.print("Digite um número: ");
            numero = sc.nextInt();
            if (numero != 0) {
                contador++;
                valor += numero;
            }
        }

        System.out.printf("A média aritmética é: %d", valor / contador);
    }
}
