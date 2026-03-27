public class ex15 {
    public static int soma_vet(int[] x) {
        int soma = 0;
        for (int i=0; i<x.length; i++) {
            soma += x[i];
        }

        return soma;
    }

    public static void main(String[] args) {
        int[] vet = {5,5,5,5,4};
        System.out.println(soma_vet(vet));
    }
}