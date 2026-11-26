import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int division(int n1,int n2){
        int resul=n1/n2;
        return resul;
    }
    public static  String raiz(int n1,int n2){
        double rai1=Math.sqrt(n1);
        double rai2=Math.sqrt(n2);
        return " y la raiz cuadrada del primer numero es "+rai1+" y la del segundo es "+rai2;
    }
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Inserta el primer numero");
            int n1 = sc.nextInt();
            System.out.println("Inserta el segundo numero");
            int n2 = sc.nextInt();
            sc.close();
            int resulDiv = division(n1, n2);
            String resulRai = raiz(n1, n2);
            System.out.println("La division da "+resulDiv+resulRai);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        /*finally {
            System.out.println("Error!:(");
        }*/

    }
}