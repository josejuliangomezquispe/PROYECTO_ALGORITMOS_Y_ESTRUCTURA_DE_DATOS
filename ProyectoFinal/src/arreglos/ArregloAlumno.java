package arreglos;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

//1. Importar la clase
import clases.Alumno;

public class ArregloAlumno {
	//2. Crear el atributo privado
	private ArrayList<Alumno> alu;
	
	//3. Crear el constructor vacio
	public ArregloAlumno() {
		alu = new ArrayList<Alumno>();
		cargarAlumnos();
	}
	
	//============LOS 3 METODOS QUE SIEMPRE VAN JUNTOS==============
	public void adicionar(Alumno x) {
		alu.add(x);
		grabarAlumnos();
	}

	public int tamanio() {
		return alu.size();
	}

	public Alumno obtener(int i) {
		return alu.get(i);
	}
	
	//==========COPIAR ALGUNOS METODOS DE LA SEMANA 11=============
	
	public Alumno buscar(int codigo) {
		Alumno x;
		for (int i=0; i<tamanio(); i++) {
			x = obtener(i);
			if (x.getCodigoAlumno() == codigo)
				return x;
		}
		return null;
	}
	
	public Alumno buscarDNI(String dni) {
		Alumno x;
		for (int i=0; i<tamanio(); i++) {
			x = obtener(i);
			if (x.getDni().equals(dni))
				return x;
		}
		return null;
	}
	
	public void eliminar(Alumno x) {
		alu.remove(x);
		grabarAlumnos();
	}
	
	
	public void actualizarArchivoAlumnos() {
		grabarAlumnos();
	}
	
	//============================================================
	
	//Metodo para guardar o escribir el txt
    private void grabarAlumnos() {
        try {
            PrintWriter pw;
            String linea;
            Alumno x;
            pw = new PrintWriter(new FileWriter("alumnos.txt"));
            for(int i=0; i<tamanio(); i++) {
                x = obtener(i);
                linea = x.getCodigoAlumno() + ";" +
                        x.getNombres() + ";" +
                        x.getApellidos() + ";" +
                        x.getDni() + ";" +
                        x.getTelefono() + ";" +
                        x.getEstado();
                pw.println(linea);
            }
            pw.close();
        }
        catch (Exception e) {
        }
    }


    //Método para abrir o leer el txt
    private void cargarAlumnos() {
        try {
            BufferedReader br;
            String linea;
            String[] s;
            int codigo, estado;
            String nombre, apellido, dni, celular;
            br = new BufferedReader(new FileReader("alumnos.txt"));
            while ((linea=br.readLine()) != null) {
                s = linea.split(";");
                codigo = Integer.parseInt(s[0].trim());
                nombre = s[1].trim();
                apellido = s[2].trim();
                dni = s[3].trim();
                celular = (s[4].trim());
                estado = Integer.parseInt(s[5].trim());
                adicionar(new Alumno(codigo, estado, nombre, apellido, celular, dni));
            }
            br.close();
        }
        catch (Exception e) {
        }
    }
	
	//============================================================
	
	public int codigoCorrelativo() {
		if (tamanio() == 0)
			return 2001;
		else
			return obtener(tamanio()-1).getCodigoAlumno() + 1;		
	}
	
	//============================================================
	
}
