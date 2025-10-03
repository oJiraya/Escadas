import java.util.Scanner;

public class Escada {

    public static int countWays(int n) {
        if (n == 0 || n == 1) return 1;
        return countWays(n - 1) + countWays(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de degraus: ");
        int n = scanner.nextInt();

        int totalWays = countWays(n);

        System.out.println("Número de possibilidades para subir " + n + " degrau(s): " + totalWays);

        scanner.close();
    }
}
