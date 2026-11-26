import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int solicitarNumero(){
        Scanner sc=new Scanner(System.in);
        boolean error = true;
        int numero=0;
        do {
            try {
                System.out.println("Inserta un numero");
                numero = sc.nextInt();
                error = false;
            }
            catch (Exception e) {
                System.out.println("Problemas "+ e.getMessage());
            }
        }while (error);
        return numero;
    }
    public static void dividir (int n1, int n2){
        int i=n1/n2;
        System.out.println("La division da "+i);
    }
    public static void main(String[] args) {
        try {
            int n1 = solicitarNumero();
            int n2 = solicitarNumero();
            dividir(n1, n2);
            raizCuadrada(n1);
            raizCuadrada(n2);
        } catch (Exception e) {
            System.out.println("Problemas "+ e.getMessage());
        }

    }
}