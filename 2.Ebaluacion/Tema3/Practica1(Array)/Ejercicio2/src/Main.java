import javax.swing.*;
import java.util.Random;

public class Main {
    public static void main (String[] args){
        int respuesta = Integer.parseInt(JOptionPane.showInputDialog("Cuantos numeros quieres generar?"));
        int[] arrayNumero=new int[respuesta];
        for (int i = 0; i < arrayNumero.length; i++) {
            arrayNumero[i]= Random.from();

        }
    }
}
