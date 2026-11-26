import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int contarCaracter (String x, char y){
        StringBuilder sb=new StringBuilder(x);
        int contador=0;
        for (int i=0;i<x.length();i++){
            if (x.charAt(i)==y){
                contador++;
            }

        }
        return contador;
    }
    public static void main(String[] args) {
        System.out.println("Introduce una frase");
        Scanner sc=new Scanner(System.in);
        String x=sc.nextLine();
        System.out.println("Introduce el caracter que deseas contar");
        char y=sc.next().charAt(0);
        int resultado=contarCaracter(x,y);
        System.out.println("La letra "+y+" se repite "+ resultado+" veces.");


    }
}