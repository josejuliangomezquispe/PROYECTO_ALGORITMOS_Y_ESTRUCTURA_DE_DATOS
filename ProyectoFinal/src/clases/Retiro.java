package clases;

public class Retiro {
	
	// Atributos Privados

		private int codigoRetiro;
		private int codigoAlumno;
		private int codigoCurso;
		
		public Retiro(int codigoRetiro, int codigoAlumno, int codigoCurso) {
			this.codigoRetiro = codigoRetiro;
			this.codigoAlumno = codigoAlumno;
			this.codigoCurso = codigoCurso;
		}

		public void setCodigoRetiro(int codigoRetiro) {
			this.codigoRetiro = codigoRetiro;
		}

		public void setCodigoAlumno(int codigoAlumno) {
			this.codigoAlumno = codigoAlumno;
		}

		public void setCodigoCurso(int codigoCurso) {
			this.codigoCurso = codigoCurso;
		}

		public int getCodigoRetiro() {
			return codigoRetiro;
		}

		public int getCodigoAlumno() {
			return codigoAlumno;
		}

		public int getCodigoCurso() {
			return codigoCurso;
		}
			
}
