package clases;

public class Asignacion {

	private int codigoAsignación, codigoDocente, CodigoCurso;

	public Asignacion(int codigoAsignación, int codigoDocente, int codigoCurso) {
		this.codigoAsignación = codigoAsignación;
		this.codigoDocente = codigoDocente;
		this.CodigoCurso = codigoCurso;
	}

	public void setCodigoAsignación(int codigoAsignación) {
		this.codigoAsignación = codigoAsignación;
	}

	public void setCodigoDocente(int codigoDocente) {
		this.codigoDocente = codigoDocente;
	}

	public void setCodigoCurso(int codigoCurso) {
		CodigoCurso = codigoCurso;
	}

	public int getCodigoAsignación() {
		return codigoAsignación;
	}

	public int getCodigoDocente() {
		return codigoDocente;
	}

	public int getCodigoCurso() {
		return CodigoCurso;
	}
	
	
}
