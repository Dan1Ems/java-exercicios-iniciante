public class ex16 {
    public static int posicao(int[] x, int y) {
        for (int i=0; i<x.length; i++) {
            if (x[i] == y) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] vet = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(posicao(vet, 5));
    }
}