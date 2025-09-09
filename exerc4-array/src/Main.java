public class Main {
    public static void main(String[] args) {
        int idades[] = {45, 3, 31, 1, 12, 17, 45, 2, 16, 7};

        System.out.println("Idades maiores que 18 anos:");
        for (int i = 0; i < 10; i++) {
            if (idades[i] > 18) {
                System.out.println(idades[i]);
            }
        }
    }
}