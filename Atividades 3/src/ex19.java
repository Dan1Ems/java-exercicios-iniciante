public class ex19 {
    public static void main(String[] args) {
        double[] vet = {3,5,7,9,1,4,8,3};
        double soma = 0;

        for (int i=0; i<vet.length; i++) {
            soma += vet[i];
        }

        double media = soma / vet.length;

        for (int i=0; i<vet.length; i++) {
            if (vet[i] > media) {
                System.out.print(vet[i] + " ");
            }
        }
    }
}
