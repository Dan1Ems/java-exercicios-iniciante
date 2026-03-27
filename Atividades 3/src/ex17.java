import java.util.Arrays;
import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[10];
        int[] vet2 = new int [vet.length];

        for (int j=0; j<vet.length; j++) {
            System.out.print("Insira os números pro primeiro vetor: ");
            int n = sc.nextInt();
            vet[j] = n;
            vet2[j] = n;
        }
        
        Arrays.sort(vet);

        for (int k=0; k<vet.length; k++) {
            System.out.print(vet2[k] + " ");
        }
        System.out.println();
        for (int k=0; k<vet.length; k++) {
            System.out.print(vet[k] + " ");
        }
    }
}