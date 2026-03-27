import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[5];
        int min, max;

        System.out.print("Insira dois números a serem adicionados no vetor: ");
        int x = sc.nextInt(), y = sc.nextInt();

        for (int i=0; i<vet.length; i++) {
            if (i == 0) {
                vet[i] = x;
            } else if (i == vet.length - 1) {
                vet[i] = y;
            }
        }
        
        for (int k=0; k<vet.length; k++) {
            System.out.print(vet[k] + " ");
        }
    }
}