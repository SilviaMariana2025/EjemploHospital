package clases;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.swing.JOptionPane;

import java.util.ArrayList; 

import clasesempleado.EmpleadoEventual;
import clasesempleado.EmpleadoPlanilla;
import clasesempleado.Medico;

public class ModeloDatos {

    HashMap<String, Paciente> pacientesMap;
    HashMap<String, EmpleadoPlanilla> empleadosPlanillaMap;
    HashMap<String, EmpleadoEventual> empleadosEventualMap;
    HashMap<String, Medico> medicosMap;
    ArrayList<CitaMedica> citasList; 

    public ModeloDatos() {
        pacientesMap = new HashMap<String, Paciente>();
        empleadosPlanillaMap = new HashMap<String, EmpleadoPlanilla>();
        empleadosEventualMap = new HashMap<String, EmpleadoEventual>();
        medicosMap = new HashMap<String, Medico>();
        citasList = new ArrayList<CitaMedica>(); 
    }

 

public void registrarPersona(Paciente miPaciente) {
    if (pacientesMap.containsKey(miPaciente.getNumeroDeDNI())) {
        System.out.println("ya existe alguien con el documento " + miPaciente.getNumeroDeDNI());
        return;
    }
    pacientesMap.put(miPaciente.getNumeroDeDNI(), miPaciente);
    System.out.println("registro paciente " + miPaciente.getNombre() + " satisfecho.");
}

public void registrarPersona(EmpleadoPlanilla miEmpPlanilla) {
    if (empleadosPlanillaMap.containsKey(miEmpPlanilla.getNumeroDeDNI())) {
        System.out.println("este empleado por planilla ya existe " + miEmpPlanilla.getNumeroDeDNI());
        return;
    }
    empleadosPlanillaMap.put(miEmpPlanilla.getNumeroDeDNI(), miEmpPlanilla);
    System.out.println("registro de empleado por plantilla " + miEmpPlanilla.getNombre() + "con exito");
}

public void registrarPersona(EmpleadoEventual miEmpEventual) {
    if (empleadosEventualMap.containsKey(miEmpEventual.getNumeroDeDNI())) {
        System.out.println("este empeado eventual ya existe " + miEmpEventual.getNumeroDeDNI());
        return;
    }
    empleadosEventualMap.put(miEmpEventual.getNumeroDeDNI(), miEmpEventual);
    System.out.println("registro de empleado eventual " + miEmpEventual.getNombre() + " con exito");
}

public void registrarPersona(Medico miMedico) {
    if (medicosMap.containsKey(miMedico.getNumeroDeDNI())) {
        System.out.println("ya existe un medico con ese numero " + miMedico.getNumeroDeDNI());
        return;
    }
    medicosMap.put(miMedico.getNumeroDeDNI(), miMedico);
    System.out.println("registro de medico " + miMedico.getNombre() + " eficaz");
}


   
   public void imprimirPacientes() {
    if (!hayPacientes()) {
        System.out.println("no hay pacientes registrados ");
        return;
    }

    String msj = "estos pacientes se han registrado:\n";
    for (Paciente paciente : pacientesMap.values()) {
        paciente.imprimirDatosPersona(msj);
    }
}

public void imprimirEmpleadosEventuales() {
    if (!hayEmpleadosEventuales()) {
        System.out.println("no hay empleados eventuales que se hayan registrados.");
        return;
    }

    String msj = "empleados eventuales registrados:\n";
    for (EmpleadoEventual empleado : empleadosEventualMap.values()) {
        empleado.imprimirDatosPersona(msj);
    }
}

public void imprimirEmpleadosPorPlanilla() {
    boolean hayEmpleados = !empleadosPlanillaMap.isEmpty();
    boolean hayMedicos = !medicosMap.isEmpty();

    if (!hayEmpleados && !hayMedicos) {
        JOptionPane.showMessageDialog(null, "no hay empleados por planilla   ni médicos registrados");
        return;
    }

    if (hayEmpleados) {
        System.out.println("empleados por planilla registrados:");
        for (EmpleadoPlanilla empleado : empleadosPlanillaMap.values()) {
            empleado.imprimirDatosPersona("");
        }
    } else {
         System.out.println("no hay empleados por   planilla registrados ");
    }

    if (hayMedicos) {
        System.out.println("\nmedicos registrados (también empleados por planilla) ---");
        for (Medico medico : medicosMap.values()) {
            medico.imprimirDatosPersona("");
        }
    } else {
        System.out.println("\nno hay médicos registrados.");
    }
}


public void imprimirMedicos() {
    if (!hayMedicos()) {
        System.out.println("no hay  medicos registrados ");
        return;
    }

    String msj = "medicos que se han registrado:\n";
    for (Medico medico : medicosMap.values()) {
        medico.imprimirDatosPersona(msj);
    }
}

public void imprimirCitasMedicasProgramadas() {
    if (!hayCitasMedicas()) {
        System.out.println("no hay citas medicas programadas.");
        return;
    }

    String msj = "citas medicas programadas:\n";
    System.out.println(msj);
    for (CitaMedica cita : citasList) {
        System.out.println(cita.informacionCitaMedica());
    }
}

public boolean hayPacientes() {
    return !pacientesMap.isEmpty();
}

public boolean hayEmpleadosEventuales() {
    return !empleadosEventualMap.isEmpty();
}

public boolean hayEmpleadosPorPlanilla() {
    return !empleadosPlanillaMap.isEmpty();
}

public boolean hayMedicos() {
    return !medicosMap.isEmpty();
}

public boolean hayCitasMedicas() {
    return !citasList.isEmpty();
}


public Medico consultarMedicoPorNombre(String nombre) {
    for (Medico medico : medicosMap.values()) {
        if (medico.getNombre().equalsIgnoreCase(nombre)) {
            return medico;
        }
    }
    return null;
}

public void registrarCitaMedica(CitaMedica miCita) {
    citasList.add(miCita);
    System.out.println("la cita medica se registro");
}

public Paciente consultarPacientePorDocumento(String documento) {
    if (documento == null) return null;
    if (pacientesMap.containsKey(documento)) {
        return pacientesMap.get(documento);
    } else {
        System.out.println("no se encontro paciente con el documento" + documento);
        return null;
    }
}


public EmpleadoEventual consultarEmpleadoEventualPorDocumento(String documento) {
    if (documento == null) return null;
    if (empleadosEventualMap.containsKey(documento)) {
        return empleadosEventualMap.get(documento);
    } else {
        System.out.println("no se encontro empleado eventual con ese documento " + documento);
        return null;
    }
}


public EmpleadoPlanilla consultarEmpleadoPorPlanillaPorDocumento(String documento) {
    if (documento == null) return null;
    if (empleadosPlanillaMap.containsKey(documento)) {
        return empleadosPlanillaMap.get(documento);
    } else {
        System.out.println("no se encontro empleado por plailla con ese documento" + documento);
        return null;
    }
}

public Medico consultarMedicoPorDocumento(String documento) {
    if (documento == null) return null;
    if (medicosMap.containsKey(documento)) {
        return medicosMap.get(documento);
    } else {
        System.out.println("no se encontro medico con ese medico" + documento);
        return null;
    }
}

}
