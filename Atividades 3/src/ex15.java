import java.util.Scanner;

public class ex15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Insira a quantidade de números: ");
        int n = sc.nextInt();

        int[] vet = new int[n];
        int contador = 0;

        for (int i=2; i<n*n; i++) {
            for (int j=2; j<n*n; j++) {
                if (j != 1 && j != i) {
                    if (i % j == 0) {
                        vet[contador] = 0;
                        break;
                    } else if (i % j != 0) {
                        vet[contador] = i;
                    }
                }
            }

            if (vet[contador] == i) {
                if (contador == n - 1) {
                    break;
                }
                contador++;
            }
        }

        for (int k=0; k<vet.length; k++) {
            System.out.print(vet[k] + " ");
        }
    }
}