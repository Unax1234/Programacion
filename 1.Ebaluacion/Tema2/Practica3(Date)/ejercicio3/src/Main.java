import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Introduce el dia en numero");
        Scanner sc=new Scanner(System.in);
        LocalDate fechaDia=LocalDate.parse(sc.nextLine());
        System.out.println("Introduce el mes en numero");
        LocalDate fechaMes=LocalDate.parse(sc.nextLine());
        System.out.println("Introduce el año");
        LocalDate fechaAño=LocalDate.parse(sc.nextLine());


    }
}