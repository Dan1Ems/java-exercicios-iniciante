public class ex1 {
    public static void main(String[] args) {
        int[] vet = {4, 2, 3};
        int soma = 0;

        for (int i=0; i<vet.length; i++) {
            soma += vet[i];
        }

        System.out.println(soma);
    }
}