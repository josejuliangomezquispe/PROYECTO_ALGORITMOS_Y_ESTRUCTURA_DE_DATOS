package arreglos;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import clases.Docente;
public class ArregloDocente {
		//1.Atributos privados de tipo ArrayList
		private ArrayList<Docente> doc;
		
		//=============================================================
		
		// 2. Constructor vacío
		public ArregloDocente() {
			doc = new ArrayList<Docente>();
			cargarDocente();
		}

		//=============================================================

		// 3. Los 3 métodos que siempre van a estar

		public void adicionar(Docente x) {
			doc.add(x);
			grabarDocente();
		}

		public int tamanio() {
			return doc.size();
		}
		
		public Docente obtener(int i) {
			return doc.get(i);	
		}
		
		// ====================Copiar Métodos de la Semana 11 ===================



		public Docente buscar(int codigo) {
			Docente x;
			for (int i = 0; i < tamanio(); i++) {
				x = obtener(i);
				if (x.getCodigoDocente() == codigo)
					return x;
			}
			return null;
		}

		public Docente buscar(String dni) {
			Docente x;
			for (int i = 0; i < tamanio(); i++) {
				x = obtener(i);
				if (x.getDni().equals(dni))
					return x;
			}
			return null;
		}

		public void eliminar(Docente x) {
			doc.remove(x);
			grabarDocente();
		}
		
		
		public void actualizarArchivo() {
			grabarDocente();
		}
		
		//============================================================
		
		//Metodo para guardar o escribir el txt
		private void grabarDocente() {
			try {
				PrintWriter pw;
				String linea;
				Docente x;
				pw = new PrintWriter(new FileWriter("docentes.txt"));
				for(int i=0; i<tamanio(); i++) {
					x = obtener(i);
					linea = x.getCodigoDocente() + ";" +
							x.getNombres() + ";" +
							x.getApellidos() + ";" +
							x.getDni() + ";" +
							x.getTelefono() + ";" +
							x.getCategoria();
					pw.println(linea);
				}
				pw.close();
			}
			catch (Exception e) {
			}
		}
		
		
		//MÃ©todo para abrir o leer el txt
		private void cargarDocente() {
			try {
				BufferedReader br;
				String linea;
				String[] s;
				int codigoDocente,categoria;
				String nombres, apellidos, dni, telefono;
				br = new BufferedReader(new FileReader("docentes.txt"));
				while ((linea=br.readLine()) != null) {
					s = linea.split(";");
					codigoDocente = Integer.parseInt(s[0].trim());
					nombres = s[1].trim();
					apellidos = s[2].trim();
					dni = s[3].trim();
					telefono = (s[4].trim());
					categoria = Integer.parseInt(s[5].trim());
					adicionar(new Docente(codigoDocente, nombres, apellidos, dni, telefono, categoria));
				}
				br.close();	
			}
			catch (Exception e) {
			}
		}

		public int codigoCorrelativo() {
			if (tamanio() == 0)
				return 1001;
			else
				return obtener(tamanio() - 1).getCodigoDocente() + 1;
		}
		
		// ================== Faltaría para cargar y guardar los datos =================== //

}