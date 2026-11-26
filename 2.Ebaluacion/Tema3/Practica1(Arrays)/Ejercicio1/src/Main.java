import javax.swing.*;
import java.util.Arrays;

public class Main {
    public static void main (String[] args){
        double [] numero = new double[10];
        for (int i = 0; i < numero.length; i++) {
            numero[i]= Double.parseDouble(JOptionPane.showInputDialog("Teclea un numero:"));
        }
        Arrays.sort(numero);
        JOptionPane.showMessageDialog(null,"El numero mas pequeño es: "+numero[0]+" y el mas grande es: "+numero[9]);
    }
}
