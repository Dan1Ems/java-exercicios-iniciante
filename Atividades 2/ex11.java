import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();
        String primo = "";

        for (int i=2; i<numero; i++) {
            if (numero % i == 0) {
                primo = "não é primo";
                break;
            } else {
                primo = "é primo";
            }
        }
        
        System.out.printf("O número %s", primo);
    }
}
