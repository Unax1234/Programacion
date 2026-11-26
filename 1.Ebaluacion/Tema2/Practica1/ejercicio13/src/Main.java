import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String resp;
        int cant=0;
        int edades=0;
        do {
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Introduce tu edad"));
            edades=edades+edad;
            cant=cant+1;
            do {
                resp=JOptionPane.showInputDialog("Quieres seguir?");
            }while (!resp.equalsIgnoreCase("si") && !resp.equalsIgnoreCase("no"));
        }while (resp.equalsIgnoreCase("si"));
        int gen=0;
        gen= edades / cant;
        JOptionPane.showMessageDialog(null,gen + " es la media");

    }
}