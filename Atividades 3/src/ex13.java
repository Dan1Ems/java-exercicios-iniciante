public class ex13 {
    public static void main(String[] args) {
        int[] vet = {1,2,3,4,5,6,7,8,9,10};
        int[] vet2 = new int[vet.length];
        int contador = 0;

        for (int i=0; i<vet.length; i++) {
            if (vet[i] % 2 == 0) {
                vet2[contador] = vet[i];
                contador++;
            }
        }
        
        for (int k=0; k<contador; k++) {
            System.out.print(vet2[k] + " ");
        }
    }
}