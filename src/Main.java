import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número: ");
        int num = sc.nextInt();
        boolean multiplo = false;

        if (num % 3 == 0) {
            System.out.println("Es multiplo de 3");
            multiplo = true;
        } else if (num % 5 == 0) {
            System.out.println("Es multiplo de 5");
            multiplo = true;
        } else if (num % 7 == 0) {
            System.out.println("Es multiplo de 7");
        }
    }
}