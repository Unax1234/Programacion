import javax.swing.*;
import java.util.ArrayList;

public class Main {
    private static String[] asignaturasValidas={"Prog", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"};
    private static ArrayList<String> nombres=new ArrayList<>();
    private static ArrayList <ArrayList<String>> asignaturas;
    public static void main(String[] args){
        try{
            char opcion;
            do {
                opcion=mostrarMenu();
                switch (opcion){
                    case 'a'->registrarAlumnos();
                    case 'b'->matricularAsignaturas();
                    //case 'c'->añadirNotas();
                    //case 'd'->notaMedia();
                    //case 'e'->mediaAlumnos();
                }
            }while (opcion!='f');
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
    public static char mostrarMenu(){
        boolean error;
        char opcion = 0;
        do {
            try{
                String respuesta= JOptionPane.showInputDialog("---Que desea hacer?---\n"+"a) Registrar alumnos\n"+
                        "b) matricular en asignaturas\n"+"c) añadir notas\n"+"d) visualizar nota media de programacion\n"+
                        "e) visualizar nota media de alumnos\n"+"f) Salir");
                if (respuesta.length()>1)
                    throw new Exception("Solo una respuesta");
                opcion=respuesta.toLowerCase().charAt(0);
                error = false;

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,e.getMessage());
                error = true;
            }
        }while (error);
        return opcion;
    }
    public static void registrarAlumnos(){
        String respuesta;
        do {
            nombres.add(JOptionPane.showInputDialog("Introduce el nombre del alumno."));
            respuesta=JOptionPane.showInputDialog("Desea agregar otro alumno o salir?");
        }while (!respuesta.equalsIgnoreCase("salir"));
    }
    public static void matricularAsignaturas(){
        String respuesta;
        do {
            String nom = JOptionPane.showInputDialog("Introduce el nombre del alumno que quieras matricular a asignaturas");
            if (nombres.contains(nom)) {
                String matricular=JOptionPane.showInputDialog("En que asignatura lo quieres matricular?");
                asignaturas.add([nombres.indexOf(nom)][asignaturas.size()-1], matricular;);

            } else {
                JOptionPane.showMessageDialog(null, "El nombre no esta en la lista");
            }
            respuesta=JOptionPane.showInputDialog("Desea seguir matriculando alumnos?");
        }while (!respuesta.equalsIgnoreCase("no"));
    }
}
