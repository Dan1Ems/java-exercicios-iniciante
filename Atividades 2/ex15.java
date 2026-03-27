import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        int numero2 = numero;
        String bin = "";

        for (int i=0; i<=numero2; i++) {
            if (numero % 2 == 0) {
                numero /= 2;
                bin = "0" + bin;
            } else if (numero == 1) {
                bin = "1" + bin;
                break;
            } else if (numero % 2 != 0) {
                numero /= 2;
                bin = "1" + bin;
            }
        }

        System.out.printf("O número %d em binário é: %s", numero2, bin);
    }
}
