import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        float alt ;
        float bas ;
        double perim ;
        System.out.println("Introduce la altura.");
        Scanner sc = new Scanner(System.in);
        alt = sc.nextFloat();
        System.out.println("Introduce la base.");
        bas = sc.nextFloat();
        sc.close();
        perim = ( alt *2) + ( bas *2);
        System.out.println("El perimetro es " + perim);


        }
    }
