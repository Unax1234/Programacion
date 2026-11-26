import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       System.out.println("Dime tu nombre");
       String nombre;
       Scanner sc = new Scanner(System.in);
       nombre = sc.nextLine();
       System.out.println("hola " + nombre);


    }
}