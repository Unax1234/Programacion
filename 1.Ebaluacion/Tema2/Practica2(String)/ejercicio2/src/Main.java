import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static String revertirPalabra(String nombre){
        StringBuilder sb=new StringBuilder(nombre);
        sb.reverse();
        return sb.toString();
    }
    public static void main(String[] args) {
        System.out.println("Introduce una palabra");
        Scanner sc=new Scanner(System.in);
        String nombre=sc.nextLine();
        String resultado= revertirPalabra(nombre);
        System.out.println(resultado);


    }
}