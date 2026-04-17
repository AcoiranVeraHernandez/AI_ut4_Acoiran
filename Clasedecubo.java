import javax.swing.*;

public class Clasedecubo {

    private int lado;

    public Clasedecubo(int lado) {
        this.lado = lado;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }


    @Override
    public String toString() {
        return "Clasedecubo{" +
                "lado=" + lado +
                '}';
    }


    public float calcularAreaBase() {
        return lado * lado;
    }

    public void imprimirAreabase() {
        JOptionPane.showMessageDialog(null, "El area base del cubo es " + calcularAreaBase());
    }

    public float calcularVolumen() {
        return lado * lado * lado;
    }

    public void imprimirVolumen() {
        JOptionPane.showMessageDialog(null, "El volumen del cubo es " + calcularVolumen());
    }

    public static int pedirDatos() {
       String valor= JOptionPane.showInputDialog("Introduzca el valor del lado");
        return Integer.parseInt(valor);
    }
}
