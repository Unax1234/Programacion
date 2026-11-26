import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DateTimeFormatter formato=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        System.out.println("Introduce la primera fecha (yyyy-MM-dd)");
        Scanner sc=new Scanner(System.in);
        LocalDate fecha1=LocalDate.parse(sc.nextLine(),formato);
        System.out.println("Introduce la segunda fecha de la misma manera");
        LocalDate fecha2=LocalDate.parse(sc.nextLine(),formato);
        //Comparar fechas
        if (fecha1.isAfter(fecha2)) {
            System.out.println("La primera fecha es mas reciente");
        } else if (fecha1.isBefore(fecha2)) {
            System.out.println("La segunda fecha es mas reciente");
        } else {
            System.out.println("Las fechas son iguales");
        }


    }
}