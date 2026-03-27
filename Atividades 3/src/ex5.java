import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int[] vet = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int  x = 0;

        System.out.print("Insira um valor: ");
        int val = sc.nextInt();

        for (int i=0; i<vet.length; i++) {
            if (vet[i] == val)  {
                System.out.println("O número está no array");
                x = 1;
                break;
            }
        }

        if (x == 0) {
            System.out.println("O número não está no array");
        }
    }
}
