import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pessoas = 15;
        double altura_maior = 0;
        double altura_menor = 9999;
        double altura_mulheres = 0;
        int contador_homens = 0;

        for (int i=1; i<=pessoas; i++) {
            System.out.print("Digite seu gênero [M/F]: ");
            String genero = sc.next();
            System.out.print("Digite sua altura: ");
            Double altura = sc.nextDouble();

            if (altura > altura_maior) {
                altura_maior = altura;
            }

            if (altura < altura_menor) {
                altura_menor = altura;
            }

            if (genero.trim().equalsIgnoreCase("F")) {
                altura_mulheres += altura;
            } else {
                contador_homens += 1;
            }
        }
        System.out.printf("%nMaior altura: %.2f%n", altura_maior);
        System.out.printf("Menor altura: %.2f%n", altura_menor);
        System.out.printf("Altura média das mulherias: %.2f%n", altura_mulheres / (pessoas - contador_homens));
        System.out.printf("Quantidade de homens: %d%n", contador_homens);
    }
}
