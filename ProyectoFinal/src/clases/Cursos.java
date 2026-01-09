package clases;

public class Cursos {
	
	private int codigoCurso;
	private int codigoDocente; 
	private String nombre; 
	private int horas;
	
	public Cursos(int codigoCurso, int codigoDocente, String nombre, int horas) {
		this.codigoCurso = codigoCurso;
		this.codigoDocente = codigoDocente;
		this.nombre = nombre;
		this.horas = horas;
	}
	public void setCodigoCurso(int codigoCurso) {
		this.codigoCurso = codigoCurso;
	}
	public void setCodigoDocente(int codigoDocente) {
		this.codigoDocente = codigoDocente;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setHoras(int horas) {
		this.horas = horas;
	}
	public int getCodigoCurso() {
		return codigoCurso;
	}
	public int getCodigoDocente() {
		return codigoDocente;
	}
	public String getNombre() {
		return nombre;
	}
	public int getHoras() {
		return horas;
	}

	
}
