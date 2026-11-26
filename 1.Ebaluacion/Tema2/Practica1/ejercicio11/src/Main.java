import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        float alt;
        float pes;
        int edad;
        String nombre;
        String sexo;
        int aptos=0;
        int aptas=0;
        int aptes=0;
        do {
            nombre=javax.swing.JOptionPane.showInputDialog("Introduce tu nombre");
            edad= Integer.parseInt(JOptionPane.showInputDialog("Introduce tu edad"));
            sexo=javax.swing.JOptionPane.showInputDialog("Introduce tu sexo");
            pes= Float.parseFloat(JOptionPane.showInputDialog("Introduce tu peso"));
            alt= Float.parseFloat(JOptionPane.showInputDialog("Introduce tu altura"));
            if (sexo.equals("hombre"))
            {
                if (alt>1.70 && pes>70)
                {
                aptos=aptos+1;
                }
            else
            {
                if (sexo.equals("mujer")) {
                    if (alt>1.60 && pes>60) {
                        aptas=aptas+1;
                    }
                }
            }
            }
            aptes=aptos+aptas;
        }
        while (aptes < 2);
        System.out.println(aptes + " han sido aptos," + aptas + " aptas," + aptos + " aptos.");


    }
}