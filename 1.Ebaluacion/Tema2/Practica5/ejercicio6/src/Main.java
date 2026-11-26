import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Introduce un numero de telefono");
        Scanner sc=new Scanner(System.in);
        String numero=sc.nextLine();
        sc.close();
        Pattern pat=Pattern.compile("^(//+34 )?(([0-9]{3}[ -]){2}[0-9]{3})$|^([0-9]{3}[- ]([0-9]{2}[-]){2})$");
        Matcher mat=pat.matcher(numero);
        if (mat.matches()){
            System.out.println("Perfecto");
        }
        else{
            System.out.println("Error");
        }

    }
}