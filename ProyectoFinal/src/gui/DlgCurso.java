package gui;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

import arreglos.ArregloCurso;
import arreglos.ArregloDocente;
import clases.*;

public class DlgCurso extends JDialog implements ActionListener {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JLabel lblCodigoCurso;
	private JLabel lblNombreCurso;
	private JLabel lblCodigoDocente;
	private JTextField txtCodigo;
	private JTextField txtNombreCurso;
	private JTextField txtHoras;
	private JButton btnBuscar;
	private JButton btnOK;
	private JButton btnOpciones;
	private JButton btnAdicionar;
	private JButton btnConsultar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JScrollPane scrollPane;
	private JTable tblPersona;
	private DefaultTableModel modelo;

	//  Tipo de operación a procesar: Adicionar, Consultar, Modificar o Eliminar
	private int tipoOperacion;
	
	//  Constantes para los tipos de operaciones
	public final static int ADICIONAR = 0;
	public final static int CONSULTAR = 1;
	public final static int MODIFICAR = 2;
	public final static int ELIMINAR  = 3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DlgCurso dialog = new DlgCurso();
					dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
					dialog.setVisible(true);
				}
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the dialog.
	 */
	public DlgCurso() {
		setResizable(false);
		setTitle("MANTENIMIENTO | CURSO");
		setBounds(100, 100, 810, 610);
		getContentPane().setLayout(null);
		
		lblCodigoCurso = new JLabel("C\u00F3digo del Curso");
		lblCodigoCurso.setBounds(10, 10, 110, 23);
		getContentPane().add(lblCodigoCurso);
		
		lblNombreCurso = new JLabel("Nombre del Curso");
		lblNombreCurso.setBounds(10, 35, 110, 23);
		getContentPane().add(lblNombreCurso);
	
		lblCodigoDocente = new JLabel("Codigo del Docente");
		lblCodigoDocente.setBounds(10, 60, 110, 23);
		getContentPane().add(lblCodigoDocente);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(134, 10, 86, 23);
		getContentPane().add(txtCodigo);
		txtCodigo.setEditable(false);
		txtCodigo.setColumns(10);

		txtNombreCurso = new JTextField();
		txtNombreCurso.setBounds(134, 35, 251, 23);
		getContentPane().add(txtNombreCurso);
		txtNombreCurso.setEditable(false);
		txtNombreCurso.setColumns(10);

		txtHoras = new JTextField();
		txtHoras.setBounds(134, 85, 86, 23);
		getContentPane().add(txtHoras);
		txtHoras.setEditable(false);
		txtHoras.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(this);
		btnBuscar.setEnabled(false);
		btnBuscar.setBounds(323, 10, 101, 23);
		getContentPane().add(btnBuscar);

		btnOK = new JButton("OK");
		btnOK.addActionListener(this);
		btnOK.setEnabled(false);
		btnOK.setBounds(280, 118, 100, 23);
		getContentPane().add(btnOK);
		
		btnOpciones = new JButton("Opciones");
		btnOpciones.addActionListener(this);
		btnOpciones.setEnabled(false);
		btnOpciones.setBounds(555, 10, 100, 98);
		getContentPane().add(btnOpciones);
		
		btnAdicionar = new JButton("Adicionar");
		btnAdicionar.addActionListener(this);
		btnAdicionar.setBounds(664, 10, 120, 23);
		getContentPane().add(btnAdicionar);

		btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(this);
		btnConsultar.setBounds(664, 35, 120, 23);
		getContentPane().add(btnConsultar);

		btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(this);
		btnModificar.setBounds(664, 60, 120, 23);
		getContentPane().add(btnModificar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(664, 85, 120, 23);
		getContentPane().add(btnEliminar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 179, 775, 381);
		getContentPane().add(scrollPane);
		
		tblPersona = new JTable();
		tblPersona.setFillsViewportHeight(true);
		scrollPane.setViewportView(tblPersona);

		modelo = new DefaultTableModel();
		modelo.addColumn("CÓDIGO CURSO");
		modelo.addColumn("CÓDIGO DOCENTE");
		modelo.addColumn("CURSO");
		modelo.addColumn("HORAS");

		tblPersona.setModel(modelo);
		
		txtCodigoDocente = new JTextField();
		txtCodigoDocente.setEditable(false);
		txtCodigoDocente.setColumns(10);
		txtCodigoDocente.setBounds(134, 60, 251, 23);
		getContentPane().add(txtCodigoDocente);
		
		JLabel lblHoras = new JLabel("Horas");
		lblHoras.setBounds(10, 89, 70, 14);
		getContentPane().add(lblHoras);
		
		ajustarAnchoColumnas();
		listar();
	}
	
	//  Declaración global
	ArregloDocente ad = new ArregloDocente();
	
	ArregloCurso ac = new ArregloCurso();
	private JTextField txtCodigoDocente;
	
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnEliminar) {
			actionPerformedBtnEliminar(arg0);
		}
		if (arg0.getSource() == btnModificar) {
			actionPerformedBtnModificar(arg0);
		}
		if (arg0.getSource() == btnConsultar) {
			actionPerformedBtnConsultar(arg0);
		}
		if (arg0.getSource() == btnAdicionar) {
			actionPerformedBtnAdicionar(arg0);
		}
		if (arg0.getSource() == btnOpciones) {
			actionPerformedBtnOpciones(arg0);
		}
		if (arg0.getSource() == btnOK) {
			actionPerformedBtnOK(arg0);
		}
		if (arg0.getSource() == btnBuscar) {
			actionPerformedBtnBuscar(arg0);
		}
	}
	protected void actionPerformedBtnBuscar(ActionEvent arg0) {
		consultarCursos();
	}
	protected void actionPerformedBtnOK(ActionEvent arg0) {
		switch (tipoOperacion) {
			case ADICIONAR:
				adicionarCursos();
				break;
			case CONSULTAR:
				consultarCursos();
				break;
			case MODIFICAR:
				modificarCursos();
				ac.actualizarArchivo();
				break;
			case ELIMINAR:
				eliminarCursos();
		}
	}
	protected void actionPerformedBtnOpciones(ActionEvent arg0) {
		txtCodigo.setText("");
		txtNombreCurso.setText("");
		txtCodigoDocente.setText("");
		txtHoras.setText("");	
		txtCodigo.setEditable(false);
		habilitarEntradas(false);
		habilitarBotones(true);
	}
	protected void actionPerformedBtnAdicionar(ActionEvent arg0) {
		tipoOperacion = ADICIONAR;
		txtCodigo.setText("" + ac.codigoCorrelativo());
		/*txtCodigoDocente.setText(""+ ad.codigoCorrelativo());*/
		habilitarEntradas(true);
		habilitarBotones(false);
		txtNombreCurso.requestFocus();
	}
	protected void actionPerformedBtnConsultar(ActionEvent arg0) {
		tipoOperacion = CONSULTAR;
		txtCodigo.setEditable(true);
		habilitarBotones(false);
		txtCodigo.requestFocus();
	}
	protected void actionPerformedBtnModificar(ActionEvent arg0) {
		tipoOperacion = MODIFICAR;
		txtCodigo.setEditable(true);
		habilitarBotones(false);
		txtCodigo.requestFocus();
	}
	protected void actionPerformedBtnEliminar(ActionEvent arg0) {
		tipoOperacion = ELIMINAR;
		txtCodigo.setEditable(true);
		habilitarBotones(false);
		txtCodigo.requestFocus();
	}
	//  Métodos tipo void (sin parámetros)
	void ajustarAnchoColumnas() {
		TableColumnModel tcm = tblPersona.getColumnModel();
		tcm.getColumn(0).setPreferredWidth(anchoColumna( 8));  // codigo
		tcm.getColumn(1).setPreferredWidth(anchoColumna(18));  // nombre
		tcm.getColumn(2).setPreferredWidth(anchoColumna(18));  // apellido
		tcm.getColumn(3).setPreferredWidth(anchoColumna(10));  // dni
	}
	void listar() {
	Cursos x;
		modelo.setRowCount(0);
		for (int i=0; i<ac.tamanio(); i++) {
			x = ac.obtener(i);
			Object[] fila = { x.getCodigoCurso(),
					          x.getCodigoDocente(),
					          x.getNombre(),
					          x.getHoras(),};
			modelo.addRow(fila);
		}
	}
	void adicionarCursos() {
		int codigoCurso = leerCodigoCurso();
        String nombreCurso = leerNombreCurso(); 
        if (nombreCurso.length() > 0) {
            int codigoDocente = leerCodigoDocente();
                int horas = leerHoras();
                	Docente d = ad.buscar(codigoDocente);
                	if(d!=null) {
                        if (ac.buscar(codigoCurso) == null) {
                            Cursos nueva = new Cursos(codigoCurso, codigoDocente, nombreCurso, horas);
                            ac.adicionar(nueva);
                            listar();
                            mensajeExito("CURSO REGISTRADO EXITOSAMENTE");
                            txtCodigo.setText("" + ac.codigoCorrelativo());
                            txtNombreCurso.setText("");
                            txtCodigoDocente.setText("");
                            txtHoras.setText("");
                            txtNombreCurso.requestFocus();
                        }
                        } else
                        	error("El código de Docente no existe", txtCodigoDocente);
        }  else {
            error("Ingrese NOMBRE correcto", txtNombreCurso);
        }
        
    }
	void consultarCursos() {
		try {

			int codigoCurso = leerCodigoCurso();
			Cursos x = ac.buscar(codigoCurso);
			
			if (x != null) {
				txtNombreCurso.setText(x.getNombre());
				txtCodigoDocente.setText("" + x.getCodigoDocente());
				txtHoras.setText(""+ x.getHoras());
				if (tipoOperacion == MODIFICAR) {
					habilitarEntradas(true);
					txtCodigo.setEditable(false);
					btnBuscar.setEnabled(false);
					btnOK.setEnabled(true);
					txtNombreCurso.requestFocus();
				}
				if (tipoOperacion == ELIMINAR) {
					txtCodigo.setEditable(false);
					btnBuscar.setEnabled(false);
					btnOK.setEnabled(true);
				}
			}
			else
				error("El código " + codigoCurso + " no existe", txtCodigo);
		}
		catch (Exception e) {
			error("Ingrese CÓDIGO correcto", txtCodigo);
		}
	}
	void modificarCursos() {
		try {
            int codigoCurso = leerCodigoCurso();
            Cursos x = ac.buscar(codigoCurso);
            if (x != null) {
                String nombreCurso = leerNombreCurso();
                if (nombreCurso.length() > 0) {
                	try {
                	int codigoDocente = leerCodigoDocente();
                	Docente d = ad.buscar(codigoDocente);
                	if(d != null) {
                		int horas = leerHoras();
                                x.setNombre(nombreCurso);
                                x.setCodigoDocente(codigoDocente);
                                x.setHoras(horas);
                                ac.actualizarArchivo();
                                limpiar();
                                listar();
                                mensajeExito("DATOS MODIFICADOS EXITOSAMENTE");
                                txtNombreCurso.requestFocus();
                	}else
                		error("El código del Docente no existe", txtCodigoDocente);
                	} catch (Exception e){
                		error("Ingrese Código correcto", txtCodigoDocente);
                	}
                } else
                    error("Ingrese NOMBRE correcto", txtNombreCurso);
            } else
                error("El código " + codigoCurso + " no existe", txtCodigo);
        } catch (Exception e) {
            error("Ingrese CÓDIGO del CURSO", txtCodigo);
        }
    }
	void eliminarCursos() {
		try {
			int codigo = leerCodigoCurso();
			Cursos x = ac.buscar(codigo);
			if (x != null) {
				int ok = confirmar("¿ Desea eliminar el registro ?");
				if (ok == 0) {
					ac.eliminar(x);
					listar();
					btnOK.setEnabled(false);
				}
			}
			else
				error("El código " + codigo + " no existe", txtCodigo);
		}
		catch (Exception e) {
			error("Ingrese CÓDIGO correcto", txtCodigo);
		}	
	}
	//  Métodos tipo void (con parámetros)
	void habilitarEntradas(boolean sino) {
		txtNombreCurso.setEditable(sino);
		txtCodigoDocente.setEditable(sino);
		txtHoras.setEditable(sino);
	}
	void habilitarBotones(boolean sino) {
		if (tipoOperacion == ADICIONAR)
			btnOK.setEnabled(!sino);
		else {
			btnBuscar.setEnabled(!sino);
			btnOK.setEnabled(false);
		}	
		btnAdicionar.setEnabled(sino);
		btnConsultar.setEnabled(sino);
		btnModificar.setEnabled(sino);
		btnEliminar.setEnabled(sino);
		btnOpciones.setEnabled(!sino);		
	}
	void limpiar(){
        txtNombreCurso.setText("");
        txtCodigoDocente.setText("");
        txtHoras.setText("");
    }
	void mensaje(String s) {
		JOptionPane.showMessageDialog(this, s, "Información", 0);
	}
	void error(String s, JTextField txt) {
		mensaje(s);
		txt.setText("");
		txt.requestFocus();
	}
	void mensajeExito(String s) {
        JOptionPane.showMessageDialog(this, s, "Información", 1);
    }
	//  Métodos que retornan valor (sin parámetros)
	int leerCodigoCurso() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}
	String leerNombreCurso() {
		return txtNombreCurso.getText().trim();
	}
	int leerCodigoDocente() {
		return Integer.parseInt(txtCodigoDocente.getText().trim());
	}
	int leerHoras() {
		return (int)Integer.parseInt(txtHoras.getText().trim());
	}

	//  Métodos que retornan valor (con parámetros)
	int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}

	double ajustar(double numero) {
		return (int)(numero * 10) / 10.0;
	}
	int confirmar(String s) {
		return JOptionPane.showConfirmDialog(this, s, "Alerta", 0, 1, null);
	}

	public void setLocationRelativeTo(ActionListener actionListener) {
		// TODO Auto-generated method stub
		
	}
}