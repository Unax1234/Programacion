import java.util.Objects;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String rep="";
        int gen=0;
        int nota;
        for (gen=0;rep.compareToIgnoreCase("si")==0; gen++)
        {
            System.out.println("Introduce la nota");
            Scanner sc=new Scanner(System.in);
            nota=sc.nextInt();
            if (nota>=6)
            {
                gen++;
            }
            System.out.println("Desea finalizar?");
            rep=sc.next();
            sc.close();
        }
        System.out.println(gen + " han aprobado.");
        /*correccion
        do
        {


        }
        
         */

    }
}

