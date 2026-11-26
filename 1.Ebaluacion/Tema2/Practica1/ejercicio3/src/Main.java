import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int nro ;
        int num ;
        int resul ;
        System.out.println("Dame el primer numero");
        Scanner sc = new Scanner(System.in);
        nro = sc.nextInt();
        System.out.println("Dame el segundo numero");
        num = sc.nextInt();
        sc.close();
        resul = nro + num ;
        System.out.println(resul + " es el resultado.");

    }
}