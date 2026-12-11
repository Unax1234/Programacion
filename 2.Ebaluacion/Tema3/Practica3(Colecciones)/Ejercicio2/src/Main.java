import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    private static Queue<LocalDate> cola1=new LinkedList<>();
    private static Queue<String> cola2= new LinkedList<>();
    public static void main(String[] args){
        solicitarDatos();
        fechaCaducidad();

    }
    public static void solicitarDatos(){
        String respuesta;
        do {
            System.out.println("Introduce el producto que desees");
            Scanner sc = new Scanner(System.in);
            String producto = sc.nextLine();
            cola2.add(producto);
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            System.out.println("Introduce la fecha de caducidad en formato dd/MM/yyyy");
            String caducidad = sc.nextLine();
            LocalDate fecha1 = LocalDate.parse(caducidad, formato);
            cola1.add(fecha1);
            System.out.println("Desea seguir añadiendo productos?");
            respuesta=sc.nextLine();
        }while(!respuesta.equalsIgnoreCase("no"));
    }
    public static void fechaCaducidad(){
        LocalDate dateHoy=LocalDate.now();

        for ( int i = 0; i <cola1.size() ; i++) {
            Period period=Period.between(cola1,dateHoy);
            System.out.println("El resultado es :"+period.getYears()+period.getMonths()+period.getDays());
            if(fecha.isBefore(LocalDate.now()))



        }

    }
}
