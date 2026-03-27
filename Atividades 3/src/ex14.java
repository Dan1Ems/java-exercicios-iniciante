public class ex14 {
    public static void main(String[] args) {
        int[] vet = {1,2,3,4,5,6,7,8,9,10};
        int soma = 0;

        for (int i=0; i<vet.length; i++) {
            if (i % 2 == 0) {
                soma += vet[i];
            }
        }

        System.out.printf("Soma: %d", soma);
    }
}