import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList <Double> lista=new ArrayList();
        String respuesta;
        do {
            lista.add(Double.valueOf(JOptionPane.showInputDialog("Introduce un numero")));
            respuesta=JOptionPane.showInputDialog("Desea seguir?");

        }while(!respuesta.equalsIgnoreCase("no"));
        try{
            char opcion;
            do {
                opcion=mostrarMenu();
                switch (opcion){
                    case 'a':
                        visualizarValores();
                        break;
                    case 'b':
                        buscarNumero();
                        break;
                    case 'c':
                        borrarNumero();
                        break;
                    case 'd':
                        convertirArray();
                        break;
                    case 'e':
                        mostrarElementos();
                        break;
                    case 'f':
                        insertarDetras();
                        break;
                    case 'g':
                        insertarPosicion();
                        break;
                    case 'h':
                        borrarElemento();
                        break;
                    case 'i':
                        sumarCalcular();
                        break;
                }
            }while (opcion != 'j');
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
    public static char mostrarMenu(){
        char opcion = 0;
        boolean error;
        do {
            try{
                String respuesta =JOptionPane.showInputDialog("Elige una opcion:\n"+"a) Visualizar el valor maximo y el minimo\n"+
                        "b) Solicitar un numero y buscarlo. Muestra un mensaje indicando si lo has encontrado o no\n"+
                        "c) Solicitar un numero, buscarlo y borrarlo\n"+"d) Convertir el arraylist en un array\n"+
                        "e) si no esta vacio mostrar el numero de elementos que tiene\n"+"f) Insertar un nuevo numero por detras\n"+
                        "g) Insertar un nuevo elemento en la posicion que indique el usuario\n"+"h) borrar un elemento de una posicion concreta\n"+
                        "i) sumar y calcular la media aritmetica de los valores contenidos\n"+"j) Salir");
                if (respuesta.length()>1)
                    throw new Exception("Solo se puede elegir una opcion");
                opcion=respuesta.toLowerCase().charAt(0);
                error = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,e.getMessage());
                error=true;
            }
        }while(error);
        return opcion;
    }
    public static void visualizarValores(){

    }
}
