import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean error=true;
        Scanner sc=new Scanner(System.in);
        do {
            System.out.println("Introduce un codigo postal");
            String codigo = sc.nextLine();

            Pattern pat = Pattern.compile("^[0-9]{5}$");
            Matcher mat = pat.matcher(codigo);
            if (mat.matches()) {
                System.out.println("Perfecto");
                error = true;
            } else {
                System.out.println("Error, son 5 numeros");
                error=false;
            }
        }while (error==false);
        sc.close();


    }
}