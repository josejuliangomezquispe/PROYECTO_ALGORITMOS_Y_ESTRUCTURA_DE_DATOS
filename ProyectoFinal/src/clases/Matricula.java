package clases;

public class Matricula {
	
	// Atributos Privados

		private int codigoMatricula;
		private int codigoAlumno;
		private int codigoCurso;
		
		public Matricula(int codigoMatricula, int codigoAlumno, int codigoCurso) {
			super();
			this.codigoMatricula = codigoMatricula;
			this.codigoAlumno = codigoAlumno;
			this.codigoCurso = codigoCurso;
		}

		public void setCodigoMatricula(int codigoMatricula) {
			this.codigoMatricula = codigoMatricula;
		}

		public void setCodigoAlumno(int codigoAlumno) {
			this.codigoAlumno = codigoAlumno;
		}

		public void setCodigoCurso(int codigoCurso) {
			this.codigoCurso = codigoCurso;
		}

		public int getCodigoMatricula() {
			return codigoMatricula;
		}

		public int getCodigoAlumno() {
			return codigoAlumno;
		}

		public int getCodigoCurso() {
			return codigoCurso;
		}
			
}
