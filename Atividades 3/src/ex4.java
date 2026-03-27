import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vet = new int[5];
        int soma = 0;
        int x;
        String str = "";

        System.out.print("Escreva 5 números inteiros:");
        for (int i=0; i<vet.length; i++) {
            x = sc.nextInt();
            vet[i] = x;
            soma += x;
            str = str + x + " ";
        }

        System.out.printf("Números: %s%nSoma:%d", str, soma);
    }
}