public class ex17 {
    public static String media(double[] x) {
        double soma = 0;
        String str = "";

        for (int i=0; i<x.length; i++) {
            soma += x[i];
        }

        double media = soma / x.length;

        for (int i=0; i<x.length; i++) {
            if (x[i] > media) {
                str += x[i] + " ";
            }
        }

        return str;
    }

    public static void main(String[] args) {
        double[] vet = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(media(vet));
    }
}