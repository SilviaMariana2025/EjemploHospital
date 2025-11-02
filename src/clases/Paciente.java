package clases;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Paciente extends Persona {

    private int numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> listaMedicamentosAlergico;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        listaMedicamentosAlergico = new ArrayList<String>();


        try {
            String input = JOptionPane.showInputDialog("colocar el # de la historia clínica");
            numeroHistoriaClinica = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "error coloque numero valido");
            numeroHistoriaClinica = 0; 
        }

        sexo = JOptionPane.showInputDialog("coloque su sexo");
        grupoSanguineo = JOptionPane.showInputDialog("coloque su  grupo sanguíneo");

        String pregunta = JOptionPane.showInputDialog("es alergico a un medicamento? (si o no)");

        if (pregunta != null && pregunta.equalsIgnoreCase("si")) {
            String medicamento;
            String continuar;

            do {
                medicamento = JOptionPane.showInputDialog("coloca el nombre del medicamento al que es alérgico");
                listaMedicamentosAlergico.add(medicamento);

                continuar = JOptionPane.showInputDialog("quiere agregar otro medicamento (si o no)");
            } while (continuar != null && continuar.equalsIgnoreCase("si"));
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        datos = "# de historia clínica: " + numeroHistoriaClinica + "\n";
        datos += "sexo: " + sexo + " \n";
        datos += "grupo sanguíneo: " + grupoSanguineo + "\n";

        if (listaMedicamentosAlergico != null && !listaMedicamentosAlergico.isEmpty()) {
            datos += "medicamentos a los que es alérgico:\n";
            for (String med : listaMedicamentosAlergico) {
                datos += "\t- " + med + "\n";
            }
        } else {
            datos += "el paciente no es alergico\n";
        }

        System.out.println(datos);
    }


    public int getNumeroHistoriaClinica() {
        return numeroHistoriaClinica;
    }

    public void setNumeroHistoriaClinica(String numeroHistoriaClinicaTexto) {
        try {
            this.numeroHistoriaClinica = Integer.parseInt(numeroHistoriaClinicaTexto);
        } catch (NumberFormatException e) {
            System.out.println(" el numero de historia clinica debe ser numero");
            this.numeroHistoriaClinica = 0;
        }
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public ArrayList<String> getListaMedicamentosAlergico() {
        return listaMedicamentosAlergico;
    }

    public void setListaMedicamentosAlergico(ArrayList<String> listaMedicamentosAlergico) {
        this.listaMedicamentosAlergico = listaMedicamentosAlergico;
    }
}
