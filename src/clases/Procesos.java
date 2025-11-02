package clases;

import javax.swing.JOptionPane;

import clases.CitaMedica;
import clases.ModeloDatos;
import clases.Paciente;
import clasesempleado.EmpleadoEventual;
import clasesempleado.EmpleadoPlanilla;
import clasesempleado.Medico;

public class Procesos {

    ModeloDatos miModeloDatos;

    public Procesos() {
        miModeloDatos = new ModeloDatos();
        presentarMenuOpciones();
    }

    private void presentarMenuOpciones() {
        String menu = "bienvenido lista hospitalaria \n\n"
                + "1. registro paciente\n"
                + "2. registro empleado\n"
                + "3. registro cita médica\n"
                + "4. impresion de información\n"
                + "5. consultar una persona por documento\n"
                + "6. salir\n\n"
                + "Seleccione una opción:\n";

        int opcion = 0;
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (NumberFormatException e) {
                System.out.println(" coloque un numero existente.");
                opcion = 0;
            }

            switch (opcion) {
    case 1:
        registrarPaciente();
        break;
    case 2:
        registrarEmpleado();
        break;
    case 3:
        registrarCitaMedica();
        break;
    case 4:
        imprimirInformacion();
        break;
    case 5:
        consultarPorDocumento();
        break;
    case 6:
        System.out.println("el sistema finalizo.");
        break;
    default:
        System.out.println("opción no valida.");
        break;
}


        } while (opcion != 6);
    }

    private void registrarPaciente() {
        Paciente miPaciente = new Paciente();
        miPaciente.registrarDatos();
        miModeloDatos.registrarPersona(miPaciente);
    }

    private void registrarEmpleado() {
        String menuTipoEmpleado = "registrar empleados\n"
                + "1. empleado eventual\n"
                + "2. empleado por planilla\n"
                + "seleccione tipo de empleado. :\n";

        int tipoEmpleado = Integer.parseInt(JOptionPane.showInputDialog(menuTipoEmpleado));

        switch (tipoEmpleado) {
            case 1:
                EmpleadoEventual miEmpleadoEventual = new EmpleadoEventual();
                miEmpleadoEventual.registrarDatos();
                miModeloDatos.registrarPersona(miEmpleadoEventual);
                break;

            case 2:
                String resp = JOptionPane.showInputDialog("es medico? (si / no):");

                if (resp != null && resp.equalsIgnoreCase("si")) {
                    Medico miMedico = new Medico();
                    miMedico.registrarDatos();
                    miModeloDatos.registrarPersona(miMedico);
                } else if (resp != null) {
                    EmpleadoPlanilla miEmpleadoPlanilla = new EmpleadoPlanilla();
                    miEmpleadoPlanilla.registrarDatos();
                    miModeloDatos.registrarPersona(miEmpleadoPlanilla);
                } else {
                    System.out.println("operación rechazada");
                }
                break;

            default:
                System.out.println("Eempleado no existe.");
                break;
        }
    }
    private void registrarCitaMedica() {
        String documentoPaciente = JOptionPane.showInputDialog("Coloque el # del paciente:");
        Paciente pacienteEncontrado = miModeloDatos.consultarPacientePorDocumento(documentoPaciente);

        if (pacienteEncontrado != null) {
            String nombreMedico = JOptionPane.showInputDialog("coloque nombre del medico:");
            Medico medicoEncontrado = miModeloDatos.consultarMedicoPorNombre(nombreMedico);

            if (medicoEncontrado != null) {
                String servicio = JOptionPane.showInputDialog("motivo de la consulta. :" );
                String fechaConsulta = JOptionPane.showInputDialog("fecha de consulta: ");
                String horaConsulta = JOptionPane.showInputDialog("hora de consulta:");
                String lugar = "Consultorio " + medicoEncontrado.getNumeroDeConsultorio();

                CitaMedica miCita = new CitaMedica(pacienteEncontrado, medicoEncontrado, servicio, fechaConsulta, horaConsulta, lugar);
                miModeloDatos.registrarCitaMedica(miCita);
            } else {
                System.out.println("medico no existe.");
            }
        } else {
            System.out.println("paciente no encontrado.");
        }
    }

    private void imprimirInformacion() {
        String menuImprimir = "listado de impresiones\n"
                + "1. pacientes\n"
                + "2. empleados eventuales\n"
                + "3. empleados por planilla\n"
                + "4. medicos\n"
                + "5. citas médicas\n"
                + "seleccione una opcion:\n";

        int opcion = 0;
        try {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menuImprimir));
        } catch (NumberFormatException e) {
            System.out.println("coloque un numero que exista");
            return;
        }

        switch (opcion) {
            case 1:
                miModeloDatos.imprimirPacientes();
                break;
            case 2:
                miModeloDatos.imprimirEmpleadosEventuales();
                break;
            case 3:
                miModeloDatos.imprimirEmpleadosPorPlanilla();
                break;
            case 4:
                miModeloDatos.imprimirMedicos();
                break;
            case 5:
                miModeloDatos.imprimirCitasMedicasProgramadas();
                break;
            default:
                System.out.println("opcion inexistente");
                break;
        }
    }
    private void consultarPorDocumento() {
    String documento = JOptionPane.showInputDialog("coloque el documento que quiere consultar:");
    if (documento == null || documento.trim().isEmpty()) {
        System.out.println("documento no encontrado.");
        return;
    }

    String menuTipo = "a que tipo de persona quiere consultar\n"
            + "1. paciente\n"
            + "2. empleado eventual\n"
            + "3. empleado por planilla\n"
            + "4. medico \n";
    int tipo = Integer.parseInt(JOptionPane.showInputDialog(menuTipo));

    switch (tipo) {
        case 1:
            Paciente p = miModeloDatos.consultarPacientePorDocumento(documento);
            if (p != null) p.imprimirDatosPersona("resultado de la consulta:\n");
            break;
        case 2:
            EmpleadoEventual ee = miModeloDatos.consultarEmpleadoEventualPorDocumento(documento);
            if (ee != null) ee.imprimirDatosPersona("resultado de la consulta:\n");
            break;
        case 3:
            EmpleadoPlanilla ep = miModeloDatos.consultarEmpleadoPorPlanillaPorDocumento(documento);
            if (ep != null) ep.imprimirDatosPersona("resultado de la consulta:\n");
            break;
        case 4:
            Medico m = miModeloDatos.consultarMedicoPorDocumento(documento);
            if (m != null) m.imprimirDatosPersona("resultado de la consulta:\n");
            break;
        default:
            System.out.println("tipo de persona no encontrada.");
            break;
    }
}

}
