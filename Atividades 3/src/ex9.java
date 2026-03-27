public class ex9 {
    public static void main(String[] args) {
        int[] vet = {3, 6, 7, 8, 9};
        int[] vet2 = new int[vet.length];
        int contador = 0;

        for (int i=0; i<vet.length; i++) {
            if (vet[i] % 3 == 0) {
                vet2[contador] = vet[i];
                contador+=1;
            }
        }

        for(int i=0; i<contador; i++){
            System.out.print(vet2[i]+" ");
        }
    }
}
