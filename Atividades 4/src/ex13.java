public class ex13 {
    public static int fatorial(int x) {
        int fat = 1;
        while (x > 0) {
            fat *= x;
            x--;
        }

        return fat;
    }

    public static void main(String[] args) {
        System.out.println(fatorial(5));
    }
}