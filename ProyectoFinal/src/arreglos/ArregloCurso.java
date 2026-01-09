package arreglos;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import clases.Cursos;

public class ArregloCurso {
		//1.Atributos privados de tipo ArrayList
		private ArrayList<Cursos> cur;
		
		//=============================================================
	
		// 2. Constructor vacío
		public ArregloCurso() {
			cur = new ArrayList<Cursos>();
			cargarCursos();
		}

		//=============================================================

		// 3. Los 3 métodos que siempre van a estar

		public void adicionar(Cursos x) {
			cur.add(x);
			grabarCursos();
		}

		public int tamanio() {
			return cur.size();
		}
		
		public Cursos obtener(int i) {
			return cur.get(i);	
		}
		
		// ====================Copiar Métodos de la Semana 11 ===================

		public Cursos buscar(int codigo) {
			Cursos x;
			for (int i = 0; i < tamanio(); i++) {
				x = obtener(i);
				if (x.getCodigoCurso() == codigo)
					return x;
			}
			return null;
		}
		public void eliminar(Cursos x) {
			cur.remove(x);
			actualizarArchivo();
		}
		
		
		public void actualizarArchivo() {
			grabarCursos();
		}
		
		//============================================================
		
		//Metodo para guardar o escribir el txt
		private void grabarCursos() {
			try {
				PrintWriter pw;
				String linea;
				Cursos x;
				pw = new PrintWriter(new FileWriter("cursos.txt"));
				for(int i=0; i<tamanio(); i++) {
					x = obtener(i);
					linea = x.getCodigoCurso() + ";" +
							x.getNombre() + ";" +
							x.getCodigoDocente() + ";" +
							x.getHoras();
					pw.println(linea);
				}
				pw.close();
			}
			catch (Exception e) {
			}
		}
		
		
		//MÃ©todo para abrir o leer el txt
		private void cargarCursos() {
			try {
				BufferedReader br;
				String linea;
				String[] s;
				int codigoCurso, codigoDocente, horas;
				String nombreCurso;
				br = new BufferedReader(new FileReader("cursos.txt"));
				while ((linea=br.readLine()) != null) {
					s = linea.split(";");
					codigoCurso = Integer.parseInt(s[0].trim());
					nombreCurso = s[1].trim();
					codigoDocente = Integer.parseInt(s[2].trim());
					horas = Integer.parseInt(s[3].trim());
					adicionar(new Cursos(codigoCurso, codigoDocente, nombreCurso, horas));
				}
				br.close();	
			}
			catch (Exception e) {
			}
		}

		public int codigoCorrelativo() {
			if (tamanio() == 0)
				return 3001;
			else
				return obtener(tamanio() - 1).getCodigoCurso() + 1;
		}
		
		// ================== Faltaría para cargar y guardar los datos =================== //

}
