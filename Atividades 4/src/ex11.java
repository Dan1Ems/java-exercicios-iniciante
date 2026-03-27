public class ex11 {
    public static double calculadora(double x, double y, String z) {
        switch (z) {
            case "*":
                return x * y;
            case "+":
                return x + y;
            case "-":
                return x - y;
            case "/":
                return x / y;
                
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println(calculadora(10, 2, "/"));
    }
}