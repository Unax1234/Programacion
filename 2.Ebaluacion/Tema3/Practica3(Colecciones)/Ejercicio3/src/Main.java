import javax.swing.*;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    private static Deque<String> deque=new ArrayDeque<>();
    public static void main(String[] args){
        try{
            char opcion;
            do {
                opcion=mostrarMenu();
                switch (opcion){
                    case 'a'->añadirLibro();
                    case 'b'->consultarLibro();
                    case 'c'->retirarLibro();
                    case 'd'->mostrarLibros();
                    case 'e'->verificarPila();
                }
            }while(opcion !='f');
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
    public static char mostrarMenu(){
        char opcion = 0;
        boolean error;
        do {
            try{
                String respuesta= JOptionPane.showInputDialog("Elige una opcion del menu\n"+"a) Añadir un libro a la pila\n"+
                        "b) Consultar el libro en la parte superior\n"+"c) Retirar el libro en la parte superior\n"+
                        "d) Mostrar todos los libros en la pila\n"+"e) Verificar si la pila esta vacia\n"+
                        "f) Salir del programa");
                if (respuesta.length()>1)
                    throw new Exception("Solo se puede elegir una opcion");
                opcion=respuesta.toLowerCase().charAt(0);
                if(opcion !='a'&&opcion !='b'&& opcion !='c' && opcion !='d' && opcion!='e'&& opcion !='f')
                    throw new Exception("La opcion elegida no es valida");
                error=false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,e.getMessage());
                error=true;
            }
        }while (error);
        return opcion;
    }
    public static void añadirLibro(){
        try {
            String respuesta = JOptionPane.showInputDialog("Introduce el titulo del libro que quieras añadir a la pila.");
            deque.addLast(respuesta);
        }catch (Exception e){
           JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
    public static void consultarLibro(){
        try {
            JOptionPane.showMessageDialog(null, deque.peek());
        }catch (Exception e){
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
    public static void retirarLibro(){
        try {
            JOptionPane.showMessageDialog(null, deque.pop());
        }catch (Exception e){
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
    public static void mostrarLibros(){
        try {
            JOptionPane.showMessageDialog(null, deque);
        }catch (Exception e){
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
    public static void verificarPila(){
        try {
            if (deque.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Esta vacia");
            } else {
                JOptionPane.showMessageDialog(null, "La pila tiene contenido");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
}
