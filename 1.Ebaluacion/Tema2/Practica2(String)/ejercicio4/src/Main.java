import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static String cadenaIndices(String x,int n1, int n2){
        StringBuilder sb=new StringBuilder(x);
        sb.replace(n1,n2,x);
        return sb.toString();
    }
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        Scanner sc=new Scanner(System.in);
        String x= sc.nextLine();
        System.out.println("Introduce dos numero ");
        int n1= sc.nextInt();
        int n2= sc.nextInt();
        String resultado=cadenaIndices(x,n1,n2).toUpperCase();
        System.out.println(resultado);

    }
}