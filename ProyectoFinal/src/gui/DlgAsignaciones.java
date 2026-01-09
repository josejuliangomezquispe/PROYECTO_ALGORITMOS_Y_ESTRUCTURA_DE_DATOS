package gui;
//FALTA MEJORAR ALGUNAS COSAS 

import arreglos.ArregloDocente;
import arreglos.ArregloCurso;
import arreglos.ArregloAsignaciones;
import clases.Docente;
import clases.Cursos;
import clases.Asignacion;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JSeparator;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class DlgAsignaciones extends JDialog implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtAsignacion;
	private JTextField txtDocente;
	private JTable tblTable;
	private JTextField txtCurso;
	private DefaultTableModel modelo;
	private JButton btnBuscar;
	private JButton btnOK;
	private JButton btnOpciones;
	private JButton btnAdicionar;
	private JButton btnConsultar;
	private JButton btnModificar;
	
	private int tipoOperacion;
	
	public final static int ADICIONAR = 0;
	public final static int CONSULTAR = 1;
	public final static int MODIFICAR = 2;
	/**
	 * Launch the application.
	 */
		public static void main(String[] args) {
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					try {
						DlgAsignaciones dialog = new DlgAsignaciones();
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
	public DlgAsignaciones() {

		setBounds(100, 100, 810, 610);
		setTitle("ASIGNACIONES DE DOCENTES");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblCodigoAsignacion = new JLabel("N\u00FAmero de Asignacion");
		lblCodigoAsignacion.setBounds(33, 42, 111, 31);
		contentPanel.add(lblCodigoAsignacion);
		
		txtAsignacion = new JTextField();
		txtAsignacion.setBounds(154, 47, 143, 20);
		contentPanel.add(txtAsignacion);
		txtAsignacion.setEditable(false);
		txtAsignacion.setColumns(10);
		
		JLabel lblDocente = new JLabel("C\u00F3digo del Docente");
		lblDocente.setBounds(33, 100, 111, 14);
		contentPanel.add(lblDocente);
		
		txtDocente = new JTextField();
		txtDocente.setBounds(154, 97, 143, 20);
		contentPanel.add(txtDocente);
		txtDocente.setEditable(false);
		txtDocente.setColumns(10);
		
		JLabel lblCurso = new JLabel("C\u00F3digo de Curso");
		lblCurso.setBounds(33, 149, 111, 14);
		contentPanel.add(lblCurso);
		
		JLabel lblTabla = new JLabel("Tabla de Registro");
		lblTabla.setForeground(new Color(54, 55, 51));
		lblTabla.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 17));
		lblTabla.setBounds(31, 258, 170, 31);
		contentPanel.add(lblTabla);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(211, 275, 573, 2);
		contentPanel.add(separator);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(32, 311, 728, 233);
		contentPanel.add(scrollPane);
		
		tblTable = new JTable();
		tblTable.setFillsViewportHeight(true);
		scrollPane.setViewportView(tblTable);
		
		txtCurso = new JTextField();
		txtCurso.setBounds(154, 146, 143, 20);
		contentPanel.add(txtCurso);
		txtCurso.setEditable(false);
		txtCurso.setColumns(10);
		
		modelo = new DefaultTableModel();
		modelo.addColumn("NÚMERO DE ASIGNACION");
		modelo.addColumn("CÓDIGO DEL DOCENTE");
		modelo.addColumn("CÓDIGO DEL CURSO");
		modelo.addColumn("NOMBRES Y APELLIDOS");
		modelo.addColumn("NOMBRE DE CURSO");
		
		tblTable.setModel(modelo);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(this);
		btnBuscar.setEnabled(false);
		btnBuscar.setBounds(348, 46, 101, 23);
		contentPanel.add(btnBuscar);

		btnOK = new JButton("OK");
		btnOK.addActionListener(this);
		btnOK.setEnabled(false);
		btnOK.setBounds(336, 190, 100, 23);
		contentPanel.add(btnOK);
		
		btnOpciones = new JButton("Opciones");
		btnOpciones.addActionListener(this);
		btnOpciones.setEnabled(false);
		btnOpciones.setBounds(487, 65, 100, 98);
		contentPanel.add(btnOpciones);
		
		btnAdicionar = new JButton("Adicionar");
		btnAdicionar.addActionListener(this);
		btnAdicionar.setBounds(628, 65, 120, 23);
		contentPanel.add(btnAdicionar);

		btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(this);
		btnConsultar.setBounds(628, 103, 120, 23);
		contentPanel.add(btnConsultar);

		btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(this);
		btnModificar.setBounds(628, 137, 120, 23);
		contentPanel.add(btnModificar);
		
		listar();
	}
	
	//Declaración global
	ArregloCurso ac = new ArregloCurso();
	ArregloDocente ad = new ArregloDocente();
	ArregloAsignaciones aa = new ArregloAsignaciones();
	
	public void actionPerformed(ActionEvent arg0) {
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
		consultarRetiro();
	}
	
	protected void actionPerformedBtnOK(ActionEvent arg0) {
		switch (tipoOperacion) {
			case ADICIONAR:
				adicionarRetiro();
				break;
			case CONSULTAR:
				consultarRetiro();
				break;
			case MODIFICAR:
				modificarRetiro();
				aa.actualizarArchivo();
				
		}
	}
		
		protected void actionPerformedBtnOpciones(ActionEvent arg0) {
			txtAsignacion.setText("");
			txtDocente.setText("");
			txtCurso.setText("");
			txtAsignacion.setText("");	
			txtAsignacion.setEditable(false);
			habilitarEntradas(false);
			habilitarBotones(true);
		}
		protected void actionPerformedBtnAdicionar(ActionEvent arg0) {
			tipoOperacion = ADICIONAR;
			txtAsignacion.setText("" + aa.codigoCorrelativoRetiro());
			habilitarEntradas(true);
			habilitarBotones(false);
			txtDocente.requestFocus();
		}
		protected void actionPerformedBtnConsultar(ActionEvent arg0) {
			tipoOperacion = CONSULTAR;
			txtAsignacion.setEditable(true);
			habilitarBotones(false);
			txtAsignacion.requestFocus();
		}
		protected void actionPerformedBtnModificar(ActionEvent arg0) {
			tipoOperacion = MODIFICAR;
			txtAsignacion.setEditable(true);
			habilitarBotones(false);
			txtAsignacion.requestFocus();
		}
		
		void listar() {
	        int posFila = 0;
	        if (modelo.getRowCount() > 0)
	            posFila = tblTable.getSelectedRow();
	        if (modelo.getRowCount() == aa.tamanio() - 1)
	            posFila = aa.tamanio() - 1;
	        if (posFila == aa.tamanio())
	            posFila--;
	        modelo.setRowCount(0);
	        Asignacion as;       
	        for (int j = 0; j < aa.tamanio(); j++) {
	            as = aa.obtener(j);
	            Docente d = ad.buscar(as.getCodigoDocente());
				
	            Cursos c = ac.buscar(as.getCodigoCurso());
	            Object[] fila = { as.getCodigoAsignación(), 
	                    as.getCodigoDocente(), 
	                    as.getCodigoCurso(),
	                    d.getNombres()+" "+d.getApellidos(),//PROBLEMAS
	                    c.getNombre(),};
	            modelo.addRow(fila);
	            
				} 
	        
	        if (aa.tamanio() > 0)
	            tblTable.getSelectionModel().setSelectionInterval(posFila, posFila);
	        
		}
		
		void adicionarRetiro() {
			int codigoAsignacion = leerCodigoAsignacion();
			int codigoDocente = leerCodigoDocente();
			int codigoCurso = leerCodigoCurso();
	                	Docente d = ad.buscar(codigoDocente);
	                	Cursos c = ac.buscar(codigoCurso);
	                	if(d!=null) {
	                		if (c!= null) {
	                        if (aa.buscarDocente(codigoAsignacion) == null) {
	                            Asignacion nueva = new Asignacion(codigoAsignacion, codigoDocente, codigoCurso);
	                            aa.adicionar(nueva);
	                            listar();
	                            mensajeExito("DOCENTE ASIGANDO EXITOSAMENTE");
	                            d.setCategoria(1);
	                            ad.actualizarArchivo();
	                            aa.actualizarArchivo();
	                            txtAsignacion.setText("" + aa.codigoCorrelativoRetiro());
	                            txtDocente.setText("");
	                            txtCurso.setText("");
	                            txtDocente.requestFocus();
	                        	}
	                        
	                        } else 
	                        	error("El código del Curso no existe", txtCurso);
	                        } else {
	                        	error("El código del Alumno no existe", txtDocente);
	                        }
	                        	
	    }
		
		void consultarRetiro() {
			try {
				int codigoAsignacion = leerCodigoAsignacion();
				Asignacion as = aa.buscar(codigoAsignacion);

				if (as != null) {
					txtDocente.setText("" + as.getCodigoDocente());
					txtCurso.setText("" + as.getCodigoCurso());
					if (tipoOperacion == MODIFICAR) {
						habilitarEntradas(true);
						txtAsignacion.setEditable(false);
						btnBuscar.setEnabled(false);
						btnOK.setEnabled(true);
						txtDocente.requestFocus();
					}
				}
			}
			catch (Exception e) {
				error("Ingrese CÓDIGO correcto", txtAsignacion);
			}
		}
		
		void modificarRetiro() {
			try {
	            int codigoRetiro = leerCodigoAsignacion();
	            Asignacion as = aa.buscar(codigoRetiro);
	            if (as != null) {
	                int codigoDocente = leerCodigoDocente();
	                Docente d = ad.buscar(codigoDocente);
	                if (d != null) {
	                	try {
	                	int codigoCurso = leerCodigoCurso();
	                	Cursos c = ac.buscar(codigoCurso);
	                	if(c != null) {
	                                as.setCodigoDocente(codigoDocente);
	                                as.setCodigoCurso(codigoCurso);
	                                aa.actualizarArchivo();
	                                limpiar();
	                                listar();
	                                mensajeExito("DATOS MODIFICADOS EXITOSAMENTE");
	                                txtDocente.requestFocus();
	                	}else
	                		error("El código del Curso no existe", txtCurso);
	                	} catch (Exception e){
	                		error("Ingrese Código correcto", txtCurso);
	                	}
	                } else
	                    error("El código de Alumno no existe", txtDocente);
	            } else
	                error("El código " + codigoRetiro + " no existe", txtAsignacion);
	        } catch (Exception e) {
	            error("Ingrese CÓDIGO del Retiro", txtAsignacion);
	        }
	    }
		//==================================================================
		
		void habilitarEntradas(boolean sino) {
			txtDocente.setEditable(sino);
			txtCurso.setEditable(sino);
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
			btnOpciones.setEnabled(!sino);		
		}
		
		void limpiar(){
	        txtAsignacion.setText("");
	        txtDocente.setText("");
	        txtCurso.setText("");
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
		
		int leerCodigoAsignacion(){
			return Integer.parseInt(txtAsignacion.getText().trim());
		}
		int leerCodigoDocente(){
			return Integer.parseInt(txtDocente.getText().trim());
		}
		int leerCodigoCurso(){
			return Integer.parseInt(txtCurso.getText().trim());
		}
		
	//  Métodos que retornan valor (con parámetros)

		double ajustar(double numero) {
			return (int)(numero * 10) / 10.0;
		}
		int confirmar(String s) {
			return JOptionPane.showConfirmDialog(this, s, "Alerta", 0, 1, null);
		}
	public void setLocationRelativeTo(ActionListener actionListener) {
		
	}
}
