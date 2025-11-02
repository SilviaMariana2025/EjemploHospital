package clases;
import javax.swing.JOptionPane;

public class Persona {

    private String numeroDeDNI;
    private String nombre;
    private String apellido;
    private String fechaDeNacimiento;
    private String direccion;
    private String ciudadDeProcedencia;

    public void imprimirDatosPersona(String datos) {
        datos += "nombre: " + nombre + "\n";
        datos += "apellido: " + apellido + "\n";
        datos += "fecha nacimiento: " + fechaDeNacimiento + "\n";
        datos += "dirección: " + direccion + "\n";
        datos += "ciudad de procedencia: " + ciudadDeProcedencia + "\n";

        System.out.println(datos);
    }

    public void registrarDatos() {
        numeroDeDNI = JOptionPane.showInputDialog("coloque el # del documento");
        nombre = JOptionPane.showInputDialog("coloque su nombre");
        apellido = JOptionPane.showInputDialog("coloque su  apellido");
        fechaDeNacimiento = JOptionPane.showInputDialog("coloca la  fecha de nacimiento (dd/mm/aaaa)");
        direccion = JOptionPane.showInputDialog("coloque su dirección");
        ciudadDeProcedencia = JOptionPane.showInputDialog("coloque su  ciudad de procedencia");
    }
    public String getNumeroDeDNI() {
        return numeroDeDNI;
    }

    public void setNumeroDeDNI(String numeroDeDNI) {
        this.numeroDeDNI = numeroDeDNI;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(String fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudadDeProcedencia() {
        return ciudadDeProcedencia;
    }

    public void setCiudadDeProcedencia(String ciudadDeProcedencia) {
        this.ciudadDeProcedencia = ciudadDeProcedencia;
    }
}
