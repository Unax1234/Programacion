import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Calculos c1=new Calculos(12);
    c1.calcularLongitud();
    c1.calcularArea();
    c1.calcularVolumen();
    System.out.println(c1.toString());


}
