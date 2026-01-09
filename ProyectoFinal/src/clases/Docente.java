package clases;

public class Docente {
	private int codigoDocente;
	private String nombres; 
	private String apellidos; 
	private int categoria;
	private String telefono;
	private String dni;	
	
	//==================================================================
	
	public Docente(int codigoDocente, String nombres, String apellidos, String dni, String telefono, int categoria) {
		this.codigoDocente = codigoDocente;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.categoria = categoria;
		this.telefono = telefono;
		this.dni = dni;
	}

	//============================================================
	
	public int getCodigoDocente() {
		return codigoDocente;
	}

	public String getNombres() {
		return nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public int getCategoria() {
		return categoria;
	}

	public String getTelefono() {
		return telefono;
	}

	public String getDni() {
		return dni;
	}

	//================================================================
	
	public void setCodigoDocente(int codigoDocente) {
		this.codigoDocente = codigoDocente;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public void setCategoria(int categoria) {
		this.categoria = categoria;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

}
