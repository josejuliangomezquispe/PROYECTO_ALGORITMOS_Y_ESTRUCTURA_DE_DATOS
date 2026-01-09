package clases;

public class Alumno {

    private int codigoAlumno, estado;
    private String nombres, apellidos, telefono, dni;

    //======================================================

    public Alumno(int codigoAlumno, int estado, String nombres, String apellidos, String telefono, String dni) {
        this.codigoAlumno = codigoAlumno;
        this.estado = estado;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.dni = dni;
    }

    //======================================================

    public void setCodigoAlumno(int codigoAlumno) {
        this.codigoAlumno = codigoAlumno;
    }
    public void setEstado(int estado) {
        this.estado = estado;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }

    //======================================================

    public int getCodigoAlumno() {
        return codigoAlumno;
    }
    public int getEstado() {
        return estado;
    }
    public String getNombres() {
        return nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getDni() {
        return dni;
    }
}
