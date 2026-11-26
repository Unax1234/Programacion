import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try{
            char opcion;
            do {
                opcion = mostrarMenu();
                switch (opcion){
                    case 'a':
                        calcularEdad();
                        break;
                    case 'b':
                       numerosPp();
                        break;
                    case 'c':
                        //palindromo();
                        break;
                }
            }while (opcion !='d');
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }


    }
    public static char mostrarMenu () {
        char opcion=0;
        boolean error;
        do {
            try {
                String respuesta= JOptionPane.showInputDialog("Elige una opcion\n"+"a) Calcular la edad de una persona\n"+
                        "b) Numeros pares y primos\n"+"c) Palíndromo\n"+"d) Salir");
                if (respuesta.length()>1)
                    throw new Exception("Solo se puede elegir una opcion del menu");
                opcion=respuesta.toLowerCase().charAt(0);
                if (opcion !='a' && opcion !='b' && opcion !='c' && opcion !='d')
                    throw new Exception("La opción elegida no es valida");
                error=false;
            }catch (IndexOutOfBoundsException e){
                error = true;
                JOptionPane.showMessageDialog(null,"Hay que indicar una opción.");
            }catch (NullPointerException e){
                error= true;
                JOptionPane.showMessageDialog(null,"Si quieres terminar elige la opcion d");
            } catch (Exception e) {
                error=true;
                JOptionPane.showMessageDialog(null,e.getMessage());
            }
        }while (error);
        return opcion;
    }
    public static void calcularEdad(){
        LocalDate date=LocalDate.now();
        DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String a=JOptionPane.showInputDialog("Introduce una fecha en formato dd/MM/yyyy");
        LocalDate fecha1=LocalDate.parse(a,formato);
        Period respuesta=compararFechas(fecha1,date);
        JOptionPane.showMessageDialog(null,"Tiene "+respuesta.getYears()+" años, "+
                respuesta.getMonths()+" meses, "+respuesta.getDays()+" dias.");


    }
    public static Period compararFechas(LocalDate fecha1,LocalDate date){
        Period period=Period.between(fecha1,date);
        return period;
    }
    public static void numerosPp(){
            int n1 = Integer.parseInt(JOptionPane.showInputDialog("Introduce un numero"));
            int n2 = Integer.parseInt(JOptionPane.showInputDialog("Introduce otro numero "));
            for (int i = n1; i < n2; i++) {
                int n3=n1+1;

            }
    }
}