import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int a;
        int b;
        int c;
        System.out.println("Introduce tres numeros");
        Scanner sc=new Scanner(System.in);
        a= sc.nextInt();
        b= sc.nextInt();
        c= sc.nextInt();
        if (a>b && a>c)
        {
            System.out.println(a + " es el numero mas grande");
            if (b > c)
                System.out.println(c + " es el mas pequeño");

            else
                System.out.println(b + " es el mas pequeño");
        }
        else
        {
            if (b > c) {
                System.out.println(b + " es el mas grande");
                if (a > c)
                    System.out.println(c + " es el mas pequeño");


                else
                    System.out.println(a + " es el mas pequeño");
            }

                    else {
                System.out.println(c + " es el mas grande");
                if (a > b)
                    System.out.println(b + " es el mas pequeño");

                else
                    System.out.println(a + " es el mas pequeño");
            }
        }











    }
}