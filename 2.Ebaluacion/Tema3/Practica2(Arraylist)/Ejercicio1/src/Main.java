import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Main {
    private static ArrayList <Double> lista= new ArrayList();
    private static double numMax;
    private static double numMin;
    private static double sumaTotal=0;
    public static void main(String[] args){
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
        System.out.println("El numero mayor de la lista es "+ Collections.max(lista));
        System.out.println("El numero menor de la lista es "+ Collections.min(lista));


    }
    public static void buscarNumero(){
        double opcion= Double.parseDouble(JOptionPane.showInputDialog("Introduce un numero y recibira un mensaje si ese numero esta o no en la lista"));
        lista.contains(opcion);
        if (lista.contains(opcion)){
            JOptionPane.showMessageDialog(null,"La lista contiene ese numero.");
        }else{
            JOptionPane.showMessageDialog(null,"La lista no contiene ese numero.");
        }
    }
    public static void borrarNumero(){
        double opcion = Double.parseDouble(JOptionPane.showInputDialog("Introduce el numero que quieras borrar, el programa lo busca y lo borra"));
        if (lista.contains(opcion)){
            lista.remove(lista.indexOf(opcion));
            JOptionPane.showMessageDialog(null,"Numero borrado.");
        }else {
            JOptionPane.showMessageDialog(null,"ese numero no esta en la lista");
        }
    }
    public static void convertirArray(){
        lista.toArray();

    }
    public static void mostrarElementos(){
        if (!lista.isEmpty()){
            JOptionPane.showMessageDialog(null,"La lista contiene: "+lista.size());
        }else {
            JOptionPane.showMessageDialog(null,"La lista esta vacia");
        }
    }
    public static void insertarDetras(){
        double opcion= Double.parseDouble(JOptionPane.showInputDialog("Introduce un nuevo numero por el final de la lista"));
        lista.add(opcion);
    }
    public static void insertarPosicion(){
        double opcion = Double.parseDouble(JOptionPane.showInputDialog("Introduce un nuevo valor"));
        int posicion = Integer.parseInt(JOptionPane.showInputDialog("Introduzca la posicion en la que quiera guardar el valor"));
        lista.add(posicion,opcion);
    }
    public static void borrarElemento(){
        int opcion= Integer.parseInt(JOptionPane.showInputDialog("Introduzca la posicion del elemento que quiera borrar"));
        lista.remove(opcion);
    }
    public static void sumarCalcular(){
        for (int i = 0; i < lista.size(); i++) {
            sumaTotal+=lista.get(i);

        }
        JOptionPane.showMessageDialog(null,"La suma total es: "+sumaTotal);

    }



}
