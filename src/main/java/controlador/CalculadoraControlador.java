package controlador;

import Modelo.CalculadoraModelo;
import vista.CalculadoraVista;

public class CalculadoraControlador {

    public static void main(String[] args) {
        CalculadoraVista vista = new CalculadoraVista();
        CalculadoraModelo modelo = new CalculadoraModelo(vista);
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
}