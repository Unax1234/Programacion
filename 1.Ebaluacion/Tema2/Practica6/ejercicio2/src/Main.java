import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static int precio= 0;
    private static int cantidad=0;
    private static int resultadof;
    private static double ivaTotal;
    private static String cabecera;
    private static String calculo;
    private static String resultadot;
    private static String iva;
    private static String ivat;
    private static final double IVA1= 0.21;
    private static final double IVA2= 0.10;
    private static final double IVA3= 0.04;
    public static void inicioFactura(String nombre){
        LocalDate date=LocalDate.now();
        DateTimeFormatter formato1=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        cabecera=("Nombre= "+ nombre+ " Fecha= "+ date.format(formato1));
    }
    public static void total(){

    }
    public static void calcular () {
        int resultado = precio * cantidad;
        calculo=(precio + "*" + cantidad + "=" + resultado);
        resultadof=+resultado;
        resultadot=("Total sin IVA = "+resultadof);

        double resultadoI = 0;
        if (precio<20){
            resultadoI=resultado*IVA1;
            iva=(resultado+"*"+IVA1+"="+resultadoI);
        } else if (precio>20&&resultado<50) {
            resultadoI=resultado*IVA2;
            iva=(resultado+"*"+IVA2+"="+resultadoI);
        } else if (precio>50) {
            resultadoI=resultado*IVA3;
            iva=(resultado+"*"+IVA3+"="+resultadoI);
        }
        ivaTotal=+resultadoI;
        ivat=("Total con IVA = "+ ivaTotal);
        System.out.println(resultado + " %21 =" + resultadoI);

    }
    public static void pedirProductos(){
        Scanner sc=new Scanner(System.in);
            try {
                System.out.println("Introduce un producto");
                String producto = sc.nextLine();
                System.out.println("Introduce el precio unitario");
                precio = sc.nextInt();
                System.out.println("Introduce la cantidad");
                cantidad = sc.nextInt();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
    }
    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Introduce tu nombre");
        while (nombre.equalsIgnoreCase("fin")){
            StringBuilder s1=new StringBuilder();
            String respuesta;
            do {
                Scanner sc = new Scanner(System.in);
                inicioFactura(nombre);
                pedirProductos();
                calcular();
                total();
                System.out.println("Desea seguir ?");
                respuesta = sc.nextLine();
            } while (respuesta.equalsIgnoreCase("no"));
        }

    }
}