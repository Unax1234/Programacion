import java.sql.Date;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LocalDate date=LocalDate.now();
        DateTimeFormatter formato1= DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter formato2= DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formato3= DateTimeFormatter.ofPattern("MMM dd,yyyy");
        System.out.println(date.format(formato1));
        System.out.println(date.format(formato2));
        System.out.println(date.format(formato3));

    }
}