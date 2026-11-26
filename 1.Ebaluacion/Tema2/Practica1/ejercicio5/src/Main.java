import java.text.MessageFormat;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        float rad ;
        double peri ;
        //Scanner sc = new Scanner(System.in);
        rad = Float.parseFloat(javax.swing.JOptionPane.showInputDialog("Dime el radio"));
        //sc.close();
        peri = Math.PI *rad *rad;
        //System.out.println("El perimetro es "+ peri)
        javax.swing.JOptionPane.showMessageDialog(null, "El perimetro es " + peri );


        }
    }
