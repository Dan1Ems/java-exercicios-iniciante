public class ex20 {
    public static String ordenar(int[] x) {
        String str = "";
        for (int i=0; i<x.length; i++) {
            for (int j=0; j<x.length; j++){
                if (x[i] < x[j]) {
                    int temp = x[i];
                    x[i] = x[j];
                    x[j] = temp;
                }
            }
        }

        for (int i=0; i<x.length; i++) {
            str += x[i] + " ";
        }
        return str;
    }

    public static void main(String[] args) {
        int[] vet = {10,9,8,7,6,5,4,3,2,1};
        System.out.println(ordenar(vet));
    }
}