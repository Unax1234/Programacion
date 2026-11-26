import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean error;
        do {
            error=true;
            System.out.println("Introduce un codigo postal de Alava");
            String codigo= sc.nextLine();
            Pattern pat=Pattern.compile("^01[0-9]{3}$");
            Matcher mat=pat.matcher(codigo);
            if (mat.matches()){
                System.out.println("Perfecto");
            }
            else{
                System.out.println("Error, tienen que ser 5 numeros empezados por 01");
                error=false;
            }
        }while (error==false);

    }
}