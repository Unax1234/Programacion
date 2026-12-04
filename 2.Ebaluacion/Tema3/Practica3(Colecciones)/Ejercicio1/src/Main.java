import javax.swing.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    enum rol{
        Porteros, Defensas, Delanteros, Centrocampistas
    }
    private static ArrayList<ArrayList<String>> roles;
    public static void main(String[] args){
        String respuesta;
        Set<String> nombres=new LinkedHashSet<>();
        do {
            nombres.add(JOptionPane.showInputDialog("Introduzca los nombres de los jugadores."));
            respuesta=JOptionPane.showInputDialog("Desea seguir añadiendo jugadores?");
        }while (!respuesta.equalsIgnoreCase("no"));
        añadirRoles();

    }
    public static void añadirRoles(){


    }
}
