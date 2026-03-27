public class ex8 {
    public static String tabuada(int x) {
        String str = "";
        for (int i=1; i<=10; i++) {
            str +=  i + " x " + x + ": " + (i*x) + "\n";
        }

        return str;
    }

    public static void main(String[] args) {
        System.out.println(tabuada(3));
    }
}
