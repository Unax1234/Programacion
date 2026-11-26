import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numero = random.nextInt(101);
        String entrada;

        System.out.println("He pensado un número entre 0 y 100.");
        System.out.println("Intenta adivinarlo.");
        System.out.println("Escribe FIN para terminar.");

        do {
            System.out.print("Introduce un número: ");
            entrada = sc.nextLine();

            if (!entrada.equalsIgnoreCase("FIN")) {
                int intento = Integer.parseInt(entrada);

                if (intento < numero) {
                    System.out.println("El número es más alto.");
                } else if (intento > numero) {
                    System.out.println("El número es más bajo.");
                } else {
                    System.out.println("¡Has acertado!");
                }
            }

        } while (!entrada.equalsIgnoreCase("FIN") &&
                !entrada.equals(String.valueOf(numero)));

        if (entrada.equalsIgnoreCase("FIN")) {
            System.out.println("Has terminado el juego.");
        }

        sc.close();
    }
}

