import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static int obtenerNumero(int rep)
    {
        int n1=0;
        int n2=1;
      for (int con=0;con<rep;con++) {
          int n3= n1+n2;
          n1=n2;
          n2=n3;
      }
      return n1;
    }

    public static void main(String[] args) {
        System.out.println("Introduce el numero de la serie de fibonacci que quieras saber.");
        Scanner sc=new Scanner(System.in);
        int rep=sc.nextInt();
        sc.close();
        int res=obtenerNumero(rep);
        System.out.println("El numero es "+res);

    }
}