public class ex10 {
    public static int vogais(String x){
        int soma = 0;
        String[] div = x.split("");

        for (int i=0; i<div.length; i++) {
            if (div[i].toLowerCase().equals("a") || div[i].toLowerCase().equals("e") || div[i].toLowerCase().equals("i") || div[i].toLowerCase().equals("o") || div[i].toLowerCase().equals("u")) {
                soma+=1;
            }
        }
        return soma;
    }

    public static void main(String[] args) {
        System.out.println(vogais("PARALELEPIPEDO"));
    }
}