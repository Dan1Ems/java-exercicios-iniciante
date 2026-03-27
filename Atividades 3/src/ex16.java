import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[10];
        int[] vet2 = new int[10];
        int[] vet3 = new int[10];
        int contador = 0;

        for (int j=0; j<vet.length; j++) {
            System.out.print("Insira os números pro primeiro vetor: ");
            int n = sc.nextInt();
            vet[j] = n;
        }

        for (int l=0; l<vet.length; l++) {
            System.out.print("Insira os números pro segundo vetor: ");
            int n2 = sc.nextInt();
            vet2[l] = n2;
        }

        for (int i=0; i<vet3.length; i++) {
            vet3[i] = vet[i] + vet2[i];
        }

        for(int k=0; k<vet3.length; k++) {
            System.out.print(vet3[k] + " ");
        }
    }
}