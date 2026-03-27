public class ex3 {
    public static void main(String[] args) {
        double[] vet = {1, 6, 4, 9};
        double mult = vet[0];
        for (int i=0; i<vet.length; i++) {
            mult *= vet[i]; 
        }

        System.out.println(mult);
    }
}