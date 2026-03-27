import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tamanhodo vetor: ");
        int n = sc.nextInt(), x = 0;
        String str = "";
        
        int[] vet = new int[n];
        
        for (int i=0; i<vet.length;i++) {
            System.out.print("Digite um número: ");
            int numero = sc.nextInt();
            for (int j=0; j<vet.length; j++) {
                if (numero == vet[j]) {
                    System.out.println("Número já existente, tente outro");
                    x = 0;
                    i -= 1;
                } else {
                    x = 1;
                }
            }
            if (x==1) {
                vet[i] = numero;
            }
        }

        for (int k=0; k<vet.length; k++) {
            str += vet[k]+" ";
        }

        System.out.println(str);
    }
}
