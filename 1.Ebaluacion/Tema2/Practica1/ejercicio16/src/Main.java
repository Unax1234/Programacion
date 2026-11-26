import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static int numeroCuadrado(int num)
    {
        int numeroImpar=1,suma=0;
        for (int cont=0;cont<num;cont++)
        {
         suma+=numeroImpar;
         numeroImpar+=2;
        }
        return suma;

    }
    public static void main(String[] args) {
        int num;
        System.out.println("Agrega un numero y yo le hago el cuadrado");
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        sc.close();
        int res=numeroCuadrado(num);
        System.out.println("El cuadrado es "+res);

    }
}