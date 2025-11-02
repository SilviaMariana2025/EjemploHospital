package clasesempleado;

import javax.swing.JOptionPane;

public class EmpleadoPlanilla extends Empleado {

    private double salarioMensual;
    private double porcentajeAdicionalPorHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        boolean datoValido = false;
        while (!datoValido) {
            try {
                salarioMensual = Double.parseDouble(
                    JOptionPane.showInputDialog("coloque el salario mensual")
                );
                datoValido = true; 
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "ingrese numero valido",
                    "dato incorrecto",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        datoValido = false;
        while (!datoValido) {
            try {
                porcentajeAdicionalPorHoraExtra = Double.parseDouble(
                    JOptionPane.showInputDialog("coloque el porcentaje adicional por hora extra:")
                );
                datoValido = true;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "valor invalido",
                    "dato incorrecto",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        datos = "salario mensual: " + salarioMensual +  "\n";
        datos += "porcentaje adicional hora extra: " + porcentajeAdicionalPorHoraExtra + "\n";

        System.out.println(datos);
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public double getPorcentajeAdicionalPorHoraExtra() {
        return porcentajeAdicionalPorHoraExtra;
    }

    public void setPorcentajeAdicionalPorHoraExtra(double porcentajeAdicionalPorHoraExtra) {
        this.porcentajeAdicionalPorHoraExtra = porcentajeAdicionalPorHoraExtra;
    }
}
