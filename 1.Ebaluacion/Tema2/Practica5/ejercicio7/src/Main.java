import com.sun.security.jgss.GSSUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Introduce una fecha en formato dd/MM/yyyy");
        Scanner sc=new Scanner(System.in);
        String año=sc.nextLine();
        DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaUno=LocalDate.parse(año,formato);
        Pattern pat=Pattern.compile("^[0-3][0-9]+/[0-1][0-9]+/[0-9][0-9][0-9][0-9]$");
        Matcher mat= pat.matcher(año);
        if (mat.matches()){
            System.out.println("Correcto");
        }
        else {
            System.out.println("Error");
        }

    }
}
// (0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/