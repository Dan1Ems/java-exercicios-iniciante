public class ex14 {
    public static String primos(int x) {
        String str = "É primo";
        for (int i=2; i<x; i++) {
            if (x % 2 == 0) {
                str = "Não é primo";
                break;
            } else if (x % i == 0){
                str =  "Não é primo";
                break;
            } else {
                str =  "É primo";
            }
        }
        return str;
    }

    public static void main(String[] args) {
        System.out.println(primos(11));
    }
}