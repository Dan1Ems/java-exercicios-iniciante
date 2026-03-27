public class ex3 {
    public static boolean paridade(int x) {
        if (x%2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println(paridade(9));
        System.out.println(paridade(10));
    }
}
