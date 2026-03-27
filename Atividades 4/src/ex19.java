public class ex19 {
    public static String maior_menor(int[] x) {
        int min = 9999999, max = 0;
        for (int i=0; i<x.length; i++) {
            if (i == 0) {
                min = x[i];
                max = x[i];
            } else if (x[i] < min) {
                min = x[i];
            } else if (x[i] > max) {
                max = x[i];
            }
        }

        return "Minimo: " + min + "\nMáximo: " + max;
    }

    public static void main(String[] args) {
        int[] vet = {4,10,345,200,120,10,627};
        System.out.println(maior_menor(vet));
    }
}