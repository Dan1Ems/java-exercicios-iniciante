import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] vet = new double[5];
        System.out.print("Insira o valor do vetor resultante: ");
        double val = sc.nextDouble();
        for (int i=0; i<vet.length; i++) {
            vet[i] = val;
            System.out.print(vet[i] + " ");
        }
    }
}
