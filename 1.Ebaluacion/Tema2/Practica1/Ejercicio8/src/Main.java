import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Primera opcion
        int dia;
        System.out.println("Introduce el dia de la semana en numero");
        Scanner sc=new Scanner(System.in);
        dia=sc.nextInt();
        sc.close();
        switch (dia){
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");

        }
        //Segunda opcion
        dia= Integer.parseInt(JOptionPane.showInputDialog("Introduce el dia de la semana en numero."));
        switch (dia){
            case 1:
                JOptionPane.showMessageDialog(null, "Lunes");
                break;
            case 2:
                JOptionPane.showInputDialog("Martes");
                break;
            case 3:
                JOptionPane.showInputDialog("Miercoles");
                break;
            case 4:
                JOptionPane.showInputDialog("Jueves");
                break;
            case 5:
                JOptionPane.showInputDialog("Viernes");
                break;
            case 6:
                JOptionPane.showInputDialog("Sabado");
                break;
            case 7:
                JOptionPane.showInputDialog("Domingo");

        }

    }
}