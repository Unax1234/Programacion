import java.util.Scanner;

public class Main {

    // Función para calcular la potencia
    public static int potencia(int base, int exponente) {
        int resultado = 1;

        for (int i = 0; i < exponente; i++) {
            resultado = resultado * base;
        }

        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la base: ");
        int base = sc.nextInt();

        System.out.print("Introduce el exponente: ");
        int exponente = sc.nextInt();

        if (base > 0 && exponente > 0) {
            System.out.println("Resultado: " + potencia(base, exponente));
        } else {
            System.out.println("La base y el exponente deben ser positivos.");
        }

        sc.close();
    }
}
