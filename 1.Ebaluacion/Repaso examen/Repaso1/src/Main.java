import javax.swing.*;
import java.time.LocalDate;

public class Main {
    private static StringBuilder factura= new StringBuilder("");
    private static double ivaNormal= 0.21;
    private static double ivaReducido=0.10;
    private static double ivaSupereducido=0.04;
    private static int totalUnitario;
    private static double totalUnitarioIva;
    private static double totalIva;
    public static void main(String[] args){
        String respuesta;
        LocalDate fecha=LocalDate.now();
        respuesta= JOptionPane.showInputDialog("Introduce tu nombre o salir para terminar");
        do {
            factura.append("Nombre: "+respuesta+" Fecha: "+fecha+"\n");
            entrada();
            respuesta= JOptionPane.showInputDialog("Introduce tu nombre o salir para terminar");
        }while (!respuesta.equalsIgnoreCase("Salir"));
    }
    public static void entrada(){
        String respuesta;
        double totalSinIva=0;
        factura.append("Lineas de detalle:\n");
        do {
            int cantidad= Integer.parseInt(JOptionPane.showInputDialog("Introduce la cantidad"));
            int precio= Integer.parseInt(JOptionPane.showInputDialog("Introduce el precio"));
            totalUnitario=cantidad*precio;
           factura.append(cantidad+"X"+precio+"="+totalUnitario+"\n");
            totalSinIva=totalSinIva+totalUnitario;
            factura.append("Total sin IVA= "+totalSinIva+"\n");
           calcularIva(totalUnitario,totalSinIva);
            respuesta=JOptionPane.showInputDialog("Desea seguir?");
        }while (!respuesta.equalsIgnoreCase("no"));
        JOptionPane.showMessageDialog(null,factura);


    }
    public static void calcularIva(int totalUnitario, double totalSinIva){
        if (totalUnitario<20){
            totalUnitarioIva=totalUnitario*ivaNormal;
            factura.append(totalUnitario+"X"+ivaNormal+"="+totalUnitarioIva+"\n");
        } else if (totalUnitario>20&&totalUnitario<50) {
            totalUnitarioIva=totalUnitario*ivaReducido;
            factura.append(totalUnitario+"X"+ivaReducido+"="+totalUnitarioIva+"\n");
        }else {
            totalUnitarioIva=totalUnitario*ivaSupereducido;
            factura.append(totalUnitario+"X"+ivaSupereducido+"="+totalUnitarioIva+"\n");
        }
        totalIva=totalIva+totalUnitarioIva;
        factura.append("Total IVA= "+totalIva+"\n");
        double totalConIva=totalSinIva+totalIva;
        factura.append("Total con IVA= "+totalConIva);

    }
}
