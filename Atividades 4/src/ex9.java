public class ex9 {
    public static int intervalo(int x, int y) {
        int soma = 0;
        if (x>y) {
            int temp = x;
            x = y;
            y = temp;
        }
        for (int i=x + 1; i<y; i++) {
            soma+=i;
        }

        return soma;
    }

    public static void main(String[] args) throws Exception {
        System.out.println(intervalo(5, 10));
    }
}