public class Main {

    public static void main(String[] args) {
        double notas[] = {3, 45, 23, 12};

        double soma = 0;

        for (int i = 0; i < 4; i++) {
            soma = soma + notas[i];
        }
        double media = soma / 4;
        System.out.println("A media das notas é: " + media);
    }
}