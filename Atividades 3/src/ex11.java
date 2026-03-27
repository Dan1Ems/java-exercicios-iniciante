import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[8];

        System.out.print("Informe dois indices a serem mudados: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.print("Informe o valor para trocar: ");
        int v = sc.nextInt();
        int z = sc.nextInt();

        for (int i=0; i<vet.length; i++) {
            if (i == x) {
                vet[i] = v;
            } else if (i == y) {
                vet[i] = z;
            }
        }
        for (int k=0; k<vet.length; k++) {
            System.out.print(vet[k] + " ");
        }
    }
}