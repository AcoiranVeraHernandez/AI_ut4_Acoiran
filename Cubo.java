import javax.swing.*;
import java.util.ArrayList;

public class Cubo {

    public static void main(String[] args) {

        ArrayList<Clasedecubo> cubos = new ArrayList<>();

        // Creamos los cubos con control de errores
        for (int i = 0; i < 3; i++) {

            int lado = 0;
            boolean valido = false;

            while (!valido) {
                try {
                    lado = Clasedecubo.pedirDatos();
                    valido = true;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null,
                            "Introduzca un número válido");
                }
            }

            cubos.add(new Clasedecubo(lado));
        }

        // Área y volumen con número de cubo
        for (int i = 0; i < cubos.size(); i++) {

            JOptionPane.showMessageDialog(null, "Cubo " + (i + 1) + "Área base: " + cubos.get(i).calcularAreaBase() + " Volumen: " + cubos.get(i).calcularVolumen());
        }

        // Mostrar ganador
        ganadorA(cubos);
    }

    // Elegimos al de mayor volumen
    public static void ganadorA(ArrayList<Clasedecubo> cubos) {

        float max = cubos.get(0).calcularVolumen();
        int ganador = 1;

        for (int i = 1; i < cubos.size(); i++) {

            float volumen = cubos.get(i).calcularVolumen();

            if (volumen > max) {
                max = volumen;
                ganador = i + 1;
            }
        }

        JOptionPane.showMessageDialog(null, "El cubo ganador es el cubo " + ganador + " con volumen " + max);
    }
}