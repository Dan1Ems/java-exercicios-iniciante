import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[5];
        int temp;

        for(int i=0; i<vet.length; i++) {
            System.out.print("Digite um número: ");
            int n = sc.nextInt();
            vet[i] = n;
        }

        for (int i=0; i<vet.length / 2; i++) {
            temp = vet[i];
            vet[i] = vet[vet.length - 1 - i];
            vet[vet.length - 1 - i] = temp;
        }

        for (int i=0; i<vet.length; i++) {
            System.out.print(vet[i] + " ");
        }
    }
}
