import java.util.Scanner;

public class ex12 {
    public static boolean senha() {
        Scanner sc = new Scanner(System.in);
        String senha;

        do { 
            System.out.print("Digite sua senha: ");
            senha = sc.next();
            
        } while (!senha.equals("1234"));

        return true;
    }

    public static void main(String[] args) {
        senha();
    }
}