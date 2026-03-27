public class ex2 {
    public static void main(String[] args) {
        int[] vet = {1, 2, 3, 4, 5};
        vet[2] = 0;

        for (int i=0; i<vet.length; i++) {
            System.out.print(vet[i] + " ");
        }
    }
}