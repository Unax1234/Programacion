import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Primera opcion
        int nota;
        System.out.println("Introduce la nota");
        Scanner sc = new Scanner(System.in);
        nota = sc.nextInt();
        sc.close();
        switch (nota) {
            case 1, 2, 3:
                System.out.println("Deficiente");
                break;
            case 4:
                System.out.println("Suspenso");
                break;
            case 5:
                System.out.println("Aprobado");
                break;
            case 6, 7:
                System.out.println("Bien");
                break;
            case 8, 9:
                System.out.println("Notable");
                break;
            case 10:
                System.out.println("Sobresaliente");
                break;
        }
    }
}