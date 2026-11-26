import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static LocalDate fechaMasReciente=LocalDate.of();
    private static String nombreFecha="";
    private static int unidadMax=0;
    private static String nombreUnidadMax="";
    private static String nombreMax="";
    public static void verificarCaducidad(LocalDate fecha,String producto){

        if(fechaMasReciente.isBefore(fecha)){
            fechaMasReciente=fecha;
            nombreFecha=producto;

        }
    }
    public static void verificarunidad(int unidad, String producto){
        if (unidad>unidadMax){
            unidadMax=unidad;
            nombreUnidadMax=producto;
        }
    }
    //public static  void verificarnombre(String producto){
        //if (producto.compareTo(nombreMax)) {

        //}


    //}
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            System.out.println("Introduce un producto");
            Scanner sc = new Scanner(System.in);
            String producto = sc.nextLine();
            //verificarnombre(producto);
            System.out.println("Introduce el numero de unidades");
            int unidad = sc.nextInt();
            verificarunidad(unidad,producto);
            System.out.println("Introduce la fecha de caducidad");
            LocalDate fecha= LocalDate.parse(sc.nextLine());
            verificarCaducidad(fecha,producto);
            System.out.println();
        }


    }
}