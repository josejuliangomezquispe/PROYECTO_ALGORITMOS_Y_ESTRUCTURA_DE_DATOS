package arreglos;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import clases.Asignacion;

public class ArregloAsignaciones {
	private ArrayList<Asignacion> asi;
	
	public ArregloAsignaciones() {
		asi = new ArrayList<Asignacion>();
		cargarDocente();
	}
	public void adicionar(Asignacion x) {
		asi.add(x);
		grabarRetiros();
	}

	public int tamanio() {
		return asi.size();
	}
	
	public Asignacion obtener(int i) {
		return asi.get(i);	
	}
	
	// ====================Copiar Métodos de la Semana 11 ===================
	
	public Asignacion buscar(int codigo) {
		Asignacion x;
		for (int i = 0; i < tamanio(); i++) {
			x = obtener(i);
			if (x.getCodigoAsignación() == codigo)
				return x;
		}
		return null;
	}
	public Asignacion buscarCurso(int codigoCurso){
        for(int i=0; i<tamanio(); i++)
            if(obtener(i).getCodigoCurso() == codigoCurso)
                return obtener(i);
        return null;
    }

    public Asignacion buscarDocente(int codigoDocente){
        for(int i=0; i<tamanio(); i++)
            if(obtener(i).getCodigoDocente() == codigoDocente)
                return obtener(i);
        return null;
    }
	public void eliminar(Asignacion x) {
		asi.remove(x);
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
			Asignacion x;
			pw = new PrintWriter(new FileWriter("asignaciones.txt"));
			for(int i=0; i<tamanio(); i++) {
				x = obtener(i);
				linea = x.getCodigoAsignación() + ";" +
						x.getCodigoDocente() + ";" +
						x.getCodigoCurso();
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
			int codigoRetiro, codigoDocente, codigoCurso;
			br = new BufferedReader(new FileReader("asignaciones.txt"));
			while ((linea=br.readLine()) != null) {
				s = linea.split(";");
				codigoRetiro = Integer.parseInt(s[0].trim());
				codigoDocente = Integer.parseInt(s[1].trim());
				codigoCurso = Integer.parseInt(s[2].trim());
				adicionar(new Asignacion(codigoRetiro, codigoDocente, codigoCurso));
			}
			br.close();	
		}
		catch (Exception e) {
		}
	}
	
	//============================================================
	
	public int codigoCorrelativoRetiro() {
		if (tamanio() == 0)
			return 6001;
		else
			return obtener(tamanio() - 1).getCodigoAsignación() + 1;
	}
}
