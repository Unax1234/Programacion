import java.util.Scanner;

public class Main {

    // Función para comprobar si un número es primo
    public static boolean esPrimo(int numero) {
        if (numero < 2) {
            return false;
        }

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número: ");
        int numero = sc.nextInt();

        System.out.println("Números primos entre 1 y " + numero + ":");

        for (int i = 1; i <= numero; i++) {
            if (esPrimo(i)) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}

