public class Main {
    public static void main(String[] args) {
        int numeros[] = {23, 12, 56, 33, 73, 61, 57, 95, 3, 15};
        System.out.println("Os valores pares são:");

        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}