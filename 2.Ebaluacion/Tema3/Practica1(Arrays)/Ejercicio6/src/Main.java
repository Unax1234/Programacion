import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Arrays paralelos: códigos fijos y contador de unidades (iniciado a 0)
        int[] codigos = {10, 23, 30, 47, 55, 65, 135, 256, 526, 663};
        int[] unidades = new int[codigos.length];
        // Ayuda de AI

        int codigoIntroducido;

        System.out.println("--- REGISTRO DE VENTAS DEL DÍA ---");
        System.out.println("Códigos válidos: 10, 23, 30, 47, 55, 65, 135, 256, 526, 663");

        // 2. Bucle principal de entrada de datos (0 para finalizar)
        do {
            System.out.print("\nIntroduce el código del producto (0 para terminar el día): ");
            codigoIntroducido = sc.nextInt();

            if (codigoIntroducido != 0) {
                // Buscamos si el código existe en el array
                int indice = buscarProducto(codigos, codigoIntroducido);

                if (indice == -1) {
                    System.out.println("Error: El código de producto no es válido.");
                } else {
                    System.out.print("Introduce las unidades vendidas: ");
                    int cant = sc.nextInt();

                    if (cant > 0) {
                        unidades[indice] += cant; // Acumulamos en la misma posición
                        System.out.println("Venta registrada correctamente.");
                    } else {
                        System.out.println("Error: La cantidad debe ser mayor que 0.");
                    }
                }
            }
        } while (codigoIntroducido != 0);

        // 3. Ordenar de menor a mayor por unidades vendidas (Método de la Burbuja)
        for (int i = 0; i < unidades.length - 1; i++) {
            for (int j = 0; j < unidades.length - 1 - i; j++) {
                if (unidades[j] > unidades[j + 1]) {
                    // Intercambiamos las unidades
                    int auxUnidades = unidades[j];
                    unidades[j] = unidades[j + 1];
                    unidades[j + 1] = auxUnidades;

                    // Intercambiamos también los códigos para mantener la pareja
                    int auxCodigo = codigos[j];
                    codigos[j] = codigos[j + 1];
                    codigos[j + 1] = auxCodigo;
                }
            }
        }

        // 4. Mostrar resultados finales
        System.out.println("\n--- RESUMEN DEL DÍA (Ordenado de menor a mayor venta) ---");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println("Producto [" + codigos[i] + "] -> " + unidades[i] + " unidades vendidas");
        }

        sc.close();
    }

    // Método auxiliar que devuelve la posición del código o -1 si no existe
    public static int buscarProducto(int[] codigos, int buscado) {
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == buscado) {
                return i;
            }
        }
        return -1;
    }
}
