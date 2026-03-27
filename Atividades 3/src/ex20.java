import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = {1,1,2,3,4,5,6,7,8,8};
        int contador = 0;

        System.out.print("Insira um número: ");
        int n = sc.nextInt();

        for (int i=0; i<vet.length; i++) {
            if (n == vet[i]) {
                contador++;
            }
        }

        if (contador > 0) {
            System.out.printf("Quantidade de vezes que o número  aparece: %d",  contador);
        } else {
            System.out.println("O número não aparece no vetor");
        }

    }
}
