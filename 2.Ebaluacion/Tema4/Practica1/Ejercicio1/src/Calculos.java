public class Calculos {
    private double radio;
    private double longitud;
    private double area;
    private double volumen;

    public Calculos(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public void calcularLongitud(){
        longitud=2*Math.PI*radio;
    }
    public void calcularArea(){
        area=Math.PI*radio*radio;
    }
    public void calcularVolumen(){
        volumen=4*Math.PI*radio*radio*radio/3;
    }

    @Override
    public String toString() {
        return "Calculos{" +
                "radio=" + radio +
                ", longitud=" + longitud +
                ", area=" + area +
                ", volumen=" + volumen +
                '}';
    }
}
