import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       try {
           char opcion;
           do {
               opcion=mostrarMenu();
               switch(opcion){
                   case 'a':
                       solicitarCadena();
                       break;
                   case 'b':
                       visualizarCaracter();
                       break;
                   case 'c':
                       convertirNumero();
                       break;
                   case 'd':
                       convertirFecha();
                       break;
               }
           }while (opcion !='e');
       } catch (Exception e) {
           JOptionPane.showMessageDialog(null, "Problemas desconocidos "+ e.getClass());
       }
    }
    public static char mostrarMenu(){
        char opcion='';
        boolean error;
        do {
            try {
                String respuesta=JOptionPane.showInputDialog("Elige una opcion: \n" +
                        "a) Teclea una cadena de caracteres \n"+
                        "b) Visualizar un caracter \n"+
                        "c) Convertir cadena en un numero \n"+
                        "d) Convertir cadena en una fecha \n"+
                        "e) Salir");
                if (respuesta.length()>1)
                    throw new Exception("Hay que elegir una opcion del menu.");
                opcion=respuesta.toLowerCase().charAt(0);
                if (opcion !='a' && opcion !='b' && opcion !='c' && opcion !='d' && opcion !='e')
                    throw new Exception("La opcion elegida no existe.");
                error=false;
            }catch (IndexOutOfBoundsException e)
        }
    }
}