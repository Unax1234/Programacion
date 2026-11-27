import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        char [] letra={'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
        StringBuilder cadena=new StringBuilder();
            int posicion;
            System.out.println("Introduzca la posición de un caracter.");
        Scanner sc = new Scanner(System.in);
        posicion = sc.nextInt();
            while (posicion != -1) {
                try {
                if (posicion > 25)
                    throw new Exception("El numero no es valido, prueba con otro");
                cadena.append(letra[posicion]);
            } catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
        System.out.println(cadena);



    }
}
