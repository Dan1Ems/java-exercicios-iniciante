import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número entre 1 e 7: ");
        int n1 = sc.nextInt();
        String dia;

        switch (n1) {
            case 1: dia = "Domingo"; break;
            case 2: dia = "Segunda"; break;
            case 3: dia = "Terça"; break;
            case 4: dia = "Quarta"; break;
            case 5: dia = "Quinta"; break;
            case 6: dia = "Sexta"; break;
            case 7: dia = "Sabado"; break;
            default:
                System.out.println("Entrada inválida");
                throw new AssertionError();
        }
        System.out.printf("O dia da semana é: %s", dia);
    }
}