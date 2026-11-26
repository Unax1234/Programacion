import javax.swing.*;
import java.nio.file.SimpleFileVisitor;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Period compararFechas(LocalDate fecha1,LocalDate fecha2){
        Period period=Period.between(fecha1,fecha2);
        return period;


    }
    public static void main(String[] args) {
        DateTimeFormatter formato=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String a = JOptionPane.showInputDialog("Teclea una fecha yyyy-MM-dd");
        LocalDate fecha1=LocalDate.parse(a,formato);
        String b = JOptionPane.showInputDialog("Teclea una fecha yyyy-MM-dd");
        LocalDate fecha2=LocalDate.parse(b,formato);
        Period respuesta = compararFechas(fecha1,fecha2);
        System.out.println("La diferencia es de: "+ respuesta.getDays()+" dias, "+respuesta.getMonths()+" meses, "+respuesta.getYears()+" años.");

    }
}