package clasesempleado;

import javax.swing.JOptionPane;

public class Medico extends EmpleadoPlanilla {

    private String especialidad;
    private int numeroDeConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        especialidad = JOptionPane.showInputDialog("coloque la especialidad del medico:");

        boolean datoValido = false;
        while (!datoValido) {
            try {
                numeroDeConsultorio = Integer.parseInt(
                    JOptionPane.showInputDialog("coloque el numero de consultorio:")
                );
                datoValido = true; 
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "numero invalido",
                    "dato incorrecto",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getNumeroDeConsultorio() {
        return numeroDeConsultorio;
    }

    public void setNumeroDeConsultorio(int numeroDeConsultorio) {
        this.numeroDeConsultorio = numeroDeConsultorio;
    }
}
