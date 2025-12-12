import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Donnez un nombre : ");
        int n = scanner.nextInt();

        int fibonacci = 1;

        while (fibonacci < n) {
            fibonacci = fibonacci + fibonacci * 2;
        }

        System.out.println("resultat: " + fibonacci);
    }
}
