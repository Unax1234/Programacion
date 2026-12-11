import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class Main {
    private static Map<Integer, String> map = new HashMap<>();
    public static void main(String[] args){
        try{
            char opcion;
            do {
                opcion=mostrarMenu();
                switch (opcion){
                    case 'a'->añadirNumero();
                    case 'b'->borrarNumero();
                    case 'c'->buscarNumero();
                    case 'd'->borrarNombre();
                    case 'e'->buscarNombre();
                }
            }while (opcion !='f');
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
    public static char mostrarMenu(){
        char opcion = 0;
        boolean error;
        do {
            try{
               String respuesta= JOptionPane.showInputDialog("Elige una opcion del menu\n"+"a) Añadir un nuevo numero\n"+
                       "b) Borrar un numero\n"+"c) Buscar un numero\n"+"d) Borrar por nombre\n"+"e) Buscar por nombre\n"+
                       "f) Salir");
               if (respuesta.length()>1)
                   throw new Exception("Solo se puede elegir una respuesta");
               opcion=respuesta.toLowerCase().charAt(0);
               if (opcion !='a' && opcion !='b' && opcion !='c' && opcion !='d' && opcion !='e' && opcion !='f')
                   throw new Exception("La opcion escojida no es valida");
               error=false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,e.getMessage());
                error=true;
            }
        }while (error);
        return opcion;
    }
    public static void añadirNumero(){
        int numero= Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero"));
        String nombre = JOptionPane.showInputDialog("Introduce el nombre");
        map.put(numero, nombre);
    }
    public static void borrarNumero(){
        int numero= Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero que quieras borrar"));
        map.remove(numero);
    }
    public static void buscarNumero(){
        int numero= Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero que deseas buscar"));
        if(map.containsKey(numero)){
            JOptionPane.showMessageDialog(null,"El numero existe");
        }else{
            JOptionPane.showMessageDialog(null,"El numero no esta en la lista");
        }
    }
    public static void borrarNombre(){
        String nombre = JOptionPane.showInputDialog("Introduce el nombre que desea borrar");
        map.remove(nombre);
    }
    public static void buscarNombre(){
        String nombre = JOptionPane.showInputDialog("Introduce el nombre que deseas borrar");
        if(map.containsValue(nombre)){
            JOptionPane.showMessageDialog(null,"El nomre esta en la lista");
        }else{
            JOptionPane.showMessageDialog(null,"El numero no esta en la lista");
        }
    }
}
