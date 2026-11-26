import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Primera opcion
        float nota ;
        System.out.println("Introduce la nota");
        Scanner sc = new Scanner(System.in);
        nota=sc.nextFloat();
        sc.close();
        if (nota < 5)
            System.out.println("No esta aprobado :(");
        else
            System.out.println("Esta aprobado :) ");

        //Segunda opcion
        nota= Float.parseFloat(javax.swing.JOptionPane.showInputDialog("Introduce la nota"));
        if (nota < 5)
            JOptionPane.showMessageDialog(null, "Esta suspendido :(");
        else
            JOptionPane.showMessageDialog(null,"Esta aprobado :) ");

    }
}