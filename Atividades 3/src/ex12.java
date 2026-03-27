public class ex12 {
    public static void main(String[] args) {
        double[] vet = {3,7,8,1,2,1,10,11,0,-1};
        double[] vet2 = new double[vet.length];
        int contador = 0;

        for (int i=0; i<vet.length; i++) {
            if (vet[i] > 5) {
                vet2[contador] = vet[i];
                contador += 1;
            }
        }
        for (int k=0; k<contador; k++) {
            System.out.print(vet2[k] + " ");
        }
    }
}