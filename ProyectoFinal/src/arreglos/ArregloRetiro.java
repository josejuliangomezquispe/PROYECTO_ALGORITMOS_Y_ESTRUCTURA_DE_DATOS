package arreglos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import clases.Retiro;
public class ArregloRetiro {
		//1.Atributos privados de tipo ArrayList
		private ArrayList<Retiro> ret;
		
		//=============================================================
		
		// 2. Constructor vacío
		public ArregloRetiro() {
			ret = new ArrayList<Retiro>();
			cargarRetiros();
		}
	
		//=============================================================
	
		// 3. Los 3 métodos que siempre van a estar
	
		public void adicionar(Retiro x) {
			ret.add(x);
			grabarRetiros();
		}
	
		public int tamanio() {
			return ret.size();
		}
		
		public Retiro obtener(int i) {
			return ret.get(i);	
		}
		
		// ====================Copiar Métodos de la Semana 11 ===================
		
		public Retiro buscar(int codigo) {
			Retiro x;
			for (int i = 0; i < tamanio(); i++) {
				x = obtener(i);
				if (x.getCodigoRetiro() == codigo)
					return x;
			}
			return null;
		}
		public Retiro buscarCurso(int codigoCurso){
	        for(int i=0; i<tamanio(); i++)
	            if(obtener(i).getCodigoCurso() == codigoCurso)
	                return obtener(i);
	        return null;
	    }

	    public Retiro buscarAlumno(int codigoAlumno){
	        for(int i=0; i<tamanio(); i++)
	            if(obtener(i).getCodigoAlumno() == codigoAlumno)
	                return obtener(i);
	        return null;
	    }
	    
	    public Retiro buscarRetirado (int codigoAlumno, int codigoCurso) {
	        for(int i=0; i<tamanio(); i++){
	            if(obtener(i).getCodigoCurso() == codigoCurso && obtener(i).getCodigoAlumno() == codigoAlumno){
	              return obtener(i);
	            }
	          }
	          return null;
	    }
	    
		public void eliminar(Retiro x) {
			ret.remove(x);
			grabarRetiros();
		}
		
		public void actualizarArchivo() {
			grabarRetiros();
		}

		//Metodo para guardar o escribir el txt
		private void grabarRetiros() {
			try {
				PrintWriter pw;
				String linea;
				Retiro x;
				pw = new PrintWriter(new FileWriter("retiros.txt"));
				for(int i=0; i<tamanio(); i++) {
					x = obtener(i);
					linea = x.getCodigoRetiro() + ";" +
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
		private void cargarRetiros() {
			try {
				BufferedReader br;
				String linea;
				String[] s;
				int codigoRetiro, codigoAlumno, codigoCurso;
				br = new BufferedReader(new FileReader("retiros.txt"));
				while ((linea=br.readLine()) != null) {
					s = linea.split(";");
					codigoRetiro = Integer.parseInt(s[0].trim());
					codigoAlumno = Integer.parseInt(s[1].trim());
					codigoCurso = Integer.parseInt(s[2].trim());
					adicionar(new Retiro(codigoRetiro, codigoAlumno, codigoCurso));
				}
				br.close();	
			}
			catch (Exception e) {
			}
		}
		
		//============================================================
		
		public int codigoCorrelativoRetiro() {
			if (tamanio() == 0)
				return 5001;
			else
				return obtener(tamanio() - 1).getCodigoRetiro() + 1;
		}
		
		// ================== Faltaría para cargar y guardar los datos =================== //

		
}


