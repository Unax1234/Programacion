import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Introduce un numero de tarjeta de credito");
        Scanner sc=new Scanner(System.in);
        String tarjeta=sc.nextLine();
        sc.close();
        Pattern pat=Pattern.compile("^[1-9]{4}+[- ][1-9]{4}+[- ][1-9]{4}+[- ][1-9]{4}$");
        Matcher mat=pat.matcher(tarjeta);
        if (mat.matches()){
            System.out.println("Perfecto");
        }
        else{
            System.out.println("Error, tienen que ser 16 digitos en grupos de 4");
        }

    }
}