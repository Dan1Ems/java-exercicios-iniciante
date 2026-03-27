public class ex18 {
    public static String inverter(String s) {
        String[] vet = s.split("");
        String str = "";

        for (int i=0; i<vet.length / 2; i++) {
            String temp = vet[i];
            vet[i] = vet[vet.length - 1 - i];
            vet[vet.length - 1 - i] = temp;
        }

        for (int i=0; i<vet.length; i++) {
            str += vet[i];
        }

        return str;
    }

    public static void main(String[] args) {
        System.out.println(inverter("Hello World"));
    }
}