public class Main {
    public static void main(String[] args) {
        double notas[] = {4, 5, 6.3, 7, 4.5, 8, 6.5, 9, 3.5, 6.9};
        double maiorNota = notas[0];

        for (int i = 1; i < 10; i++) {
            if (notas[i] > maiorNota) {
                maiorNota = notas[i];
            }
        }
        System.out.println("A maior nota é " + maiorNota);
    }
}