import javax.swing.*;

public class Main{
    public static void main (String[] args){
        int [][] arrayMulti;
        int nalumnos= Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de alumnos."));
        int asignaturas= Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de asignaturas."));
        arrayMulti=new int[nalumnos][asignaturas];
        for (int i = 0; i < arrayMulti.length; i++)
            for (int x = 0;x<arrayMulti[i].length;x++)
                arrayMulti[i][x]= Integer.parseInt(JOptionPane.showInputDialog("Introduce la nota."));


    }
}
