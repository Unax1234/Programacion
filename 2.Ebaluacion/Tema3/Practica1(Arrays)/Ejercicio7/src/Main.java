import javax.swing.*;

public class Main {
    private static int [][] arrayMultiple=new int[4][4];
    public static void main (String[] args){
        try{
            char opcion;
            do {
                opcion=mostrarMenu();
                switch (opcion){
                    case 'a':
                        solicitarNumeros();
                        break;
                    case 'b':
                        sumarFila();
                        break;
                    case 'c':
                        sumaColumna();
                        break;
                    case 'd':
                        diagonalPrincipal();
                        break;
                    case 'e':
                        diagonalInversa();
                        break;
                    case 'f':
                        mediaMatriz();
                        break;
                }
            }while (opcion !='g');
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }
    public static char mostrarMenu(){
        boolean error;
        char opcion = 0;
        do {
            try {
                String respuesa=JOptionPane.showInputDialog("Elige una opcion:\n"+"a) Rellenar matriz de numeros\n"+
                        "b) Suma de una fila que se desee\n"+ "c) Suma de una columna que se desee\n"+"d) Sumar la diagonal principal\n"+
                        "e) Sumar la diagonal inversa\n"+"f) La media de todos los valores de la matriz\n"+"g) Salir");
                if (respuesa.length()>1)
                    throw new Exception("Solo se puede seleccionar un numero");
                 opcion=respuesa.toLowerCase().charAt(0);
                 if(opcion !='a'&& opcion!='b'&& opcion !='c'&& opcion !='d'&&opcion !='e'&& opcion !='f'&& opcion !='g')
                     throw new Exception("La respuesta no es la correcta");
                 error=false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,e.getMessage());
                error=true;
            }
        }while (error);
        return opcion;
    }
    public static void solicitarNumeros(){
        for (int i = 0; i < arrayMultiple.length; i++)
            for (int x=0;x<arrayMultiple[i].length;x++)
                arrayMultiple[i][x]=





    }
}
