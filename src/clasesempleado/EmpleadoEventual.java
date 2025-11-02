package clasesempleado;

import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {

    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        boolean datoValido = false;
        while (!datoValido) {
            try {
                honorariosPorHora = Double.parseDouble(
                    JOptionPane.showInputDialog("coloque la remuneración por hora:")
                );
                datoValido = true; 
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "coloque un valor valido",
                    "dato incorrecto",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        fechaTerminoContrato = JOptionPane.showInputDialog(
            "coloque la fecha de finalización del contrato (dd/mm/aaaa):"
        );
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        datos = "remuneración por hora: " + honorariosPorHora + "\n";
        datos += "fecha de finalización de contrato:    " + fechaTerminoContrato + "\n";

        System.out.println(datos);
    }

    public double getHonorariosPorHora() {
        return honorariosPorHora;
    }

    public void setHonorariosPorHora(double honorariosPorHora) {
        this.honorariosPorHora = honorariosPorHora;
    }

    public String getFechaTerminoContrato() {
        return fechaTerminoContrato;
    }

    public void setFechaTerminoContrato(String fechaTerminoContrato) {
        this.fechaTerminoContrato = fechaTerminoContrato;
    }
}
