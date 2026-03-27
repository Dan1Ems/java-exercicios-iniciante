import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Escreva o preço do produto: ");
        double pProduto = sc.nextDouble();
        double desconto = pProduto - (pProduto * 10/100);
        System.out.printf("Valor com desconto: %.2f", desconto);
    }
}