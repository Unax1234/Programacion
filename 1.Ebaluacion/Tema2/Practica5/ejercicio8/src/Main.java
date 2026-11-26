import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void verificarUno(String nombre){
        Pattern pat=Pattern.compile("^[a-zA-Z]/w{3,15}");
        Matcher mat=pat.matcher(nombre);
        if (mat.matches()){
            System.out.println("Perfecto");
        }
        else {
            System.out.println("Error");
        }
    }
    public static void main(String[] args) {
        System.out.println("Introduce un nombre que deba tener entre 4y16 digitos");
        Scanner sc=new Scanner(System.in);
        String nombre=sc.nextLine();
        verificarUno(nombre);


    }
}