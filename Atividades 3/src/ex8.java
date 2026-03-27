import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        int[] vet = {5, 10, 2, 3, 45, 9, 1, 20, 21, 22};
        int min = 0;
        int max = 0;

        for (int i=0; i<vet.length; i++) {
            if (i==0) {
                min = vet[i];
                max = vet[i];
            } else if (min > vet[i]) {
                min = vet[i];
            } else if (max < vet[i]){
                max = vet[i];
            }
        }

        System.out.printf("Minimo: %d%nMáximo: %d", min, max);
    }
}
