package arreglos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import clases.Matricula;
public class ArregloMatricula {
		//1.Atributos privados de tipo ArrayList
		private ArrayList<Matricula> mat;
		
		//=============================================================
		
		// 2. Constructor vacío
		public ArregloMatricula() {
			mat = new ArrayList<Matricula>();
			cargarMatriculas();
		}
	
		//=============================================================
	
		// 3. Los 3 métodos que siempre van a estar
	
		public void adicionar(Matricula x) {
			mat.add(x);
			grabarMatriculas();
		}
	
		public int tamanio() {
			return mat.size();
		}
		
		public Matricula obtener(int i) {
			return mat.get(i);	
		}
		
		// ====================Copiar Métodos de la Semana 11 ===================
		
		public Matricula buscar(int codigo) {
			Matricula x;
			for (int i = 0; i < tamanio(); i++) {
				x = obtener(i);
				if (x.getCodigoMatricula() == codigo)
					return x;
			}
			return null;
		}

		public Matricula buscarCurso(int codigoCurso){
	        for(int i=0; i<tamanio(); i++)
	            if(obtener(i).getCodigoCurso() == codigoCurso)
	                return obtener(i);
	        return null;
	    }

	    public Matricula buscarAlumno(int codigoAlumno){
	        for(int i=0; i<tamanio(); i++)
	            if(obtener(i).getCodigoAlumno() == codigoAlumno)
	                return obtener(i);
	        return null;
	    }
	    
	    public Matricula buscarMatriculado (int codigoAlumno, int codigoCurso) {
	        for(int i = 0; i<tamanio(); i++){
	            if(obtener(i).getCodigoCurso() == codigoCurso && obtener(i).getCodigoAlumno() == codigoAlumno){
	              return obtener(i);
	            }
	          }
	          return null;
	    }


	    public int contarMatriculas(int codigoCurso) {
	        int contador = 0;
	        for( int i = 0; i < tamanio(); i++) {
	            if(obtener(i).getCodigoCurso() == codigoCurso) {
	                contador++;
	            }
	        }
	        return contador;
	    }
	    
		public void eliminar(Matricula x) {
			mat.remove(x);
			grabarMatriculas();
		}
		
		public void actualizarArchivo() {
			grabarMatriculas();
		}

		//Metodo para guardar o escribir el txt
		private void grabarMatriculas() {
			try {
				PrintWriter pw;
				String linea;
				Matricula x;
				pw = new PrintWriter(new FileWriter("matriculas.txt"));
				for(int i=0; i<tamanio(); i++) {
					x = obtener(i);
					linea = x.getCodigoMatricula() + ";" +
							x.getCodigoAlumno() + ";" +
							x.getCodigoCurso();
					pw.println(linea);
				}
				pw.close();
			}
			catch (Exception e) {
			}
		}
		
		
		//MÃ©todo para abrir o leer el txt
		private void cargarMatriculas() {
			try {
				BufferedReader br;
				String linea;
				String[] s;
				int codigoMatricula, codigoAlumno, codigoCurso;
				br = new BufferedReader(new FileReader("matriculas.txt"));
				while ((linea=br.readLine()) != null) {
					s = linea.split(";");
					codigoMatricula = Integer.parseInt(s[0].trim());
					codigoAlumno = Integer.parseInt(s[1].trim());
					codigoCurso = Integer.parseInt(s[2].trim());
					adicionar(new Matricula(codigoMatricula, codigoAlumno, codigoCurso));
				}
				br.close();	
			}
			catch (Exception e) {
			}
		}
		
		//============================================================
		
		public int codigoCorrelativoMatricula() {
			if (tamanio() == 0)
				return 4001;
			else
				return obtener(tamanio() - 1).getCodigoMatricula() + 1;
		}
		
		// ================== Faltaría para cargar y guardar los datos =================== //

		
}

