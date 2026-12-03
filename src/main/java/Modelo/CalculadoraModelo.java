package Modelo;

import vista.CalculadoraVista;
import javax.swing.JOptionPane;

public class CalculadoraModelo {

    private  CalculadoraVista vista;

    public CalculadoraModelo(CalculadoraVista vista) {
        this.vista = vista;

        vista.suma.addActionListener(e -> sumar());
        vista.resta.addActionListener(e -> restar());
        vista.multiplicacion.addActionListener(e -> multiplicar());
        vista.division.addActionListener(e -> dividir());
        vista.limpiar.addActionListener(e -> limpiar());
    }

    private double obtenerNumero1() {
        return Double.parseDouble(vista.numuno.getText());
    }
    private double obtenerNumero2() {
        return Double.parseDouble(vista.numdos.getText());
    }

    // Mostrar resultado
    private void mostrarResultado(double resultado) {
        vista.resultado.setText(String.valueOf(resultado));
    }

    private void sumar() {
        try {
            double n1 = obtenerNumero1();
            double n2 = obtenerNumero2();

            mostrarResultado(n1 + n2);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Ingresa los dos números correctamente");
        }
    }

    private void restar() {
        try {
            double n1 = obtenerNumero1();
            double n2 = obtenerNumero2();

            mostrarResultado(n1 - n2);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Ingresa los dos números correctamente");
        }
    }

   
    private void multiplicar() {
        try {
            double n1 = obtenerNumero1();
            double n2 = obtenerNumero2();

            mostrarResultado(n1 * n2);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Ingresa los dos números correctamente");
        }
    }

 
    private void dividir() {
        try {
            double n1 = obtenerNumero1();
            double n2 = obtenerNumero2();

            if (n2 == 0) {
                JOptionPane.showMessageDialog(vista, "No se puede dividir entre cero");
                return;
            }

            mostrarResultado(n1 / n2);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Ingresa los dos números correctamente");
        }
    }

    // Limpiar
    private void limpiar() {
        vista.numuno.setText("");
        vista.numdos.setText("");
        vista.resultado.setText("");
        vista.numuno.requestFocus();
    }
}