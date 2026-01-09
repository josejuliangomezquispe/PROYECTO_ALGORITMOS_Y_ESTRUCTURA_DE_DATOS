package gui;
//FALTA MEJORAR ALGUNAS COSAS 

import arreglos.*;
import clases.*;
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

public class DlgRetiro extends JDialog implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtRetiro;
	private JTextField txtAlumno;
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
						DlgRetiro dialog = new DlgRetiro();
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
	public DlgRetiro() {

		setBounds(100, 100, 810, 610);
		setTitle("PROCESO - RETIROS");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblCodigoRetiro = new JLabel("N\u00FAmero de Retiro");
		lblCodigoRetiro.setBounds(33, 42, 111, 31);
		contentPanel.add(lblCodigoRetiro);
		
		txtRetiro = new JTextField();
		txtRetiro.setBounds(154, 47, 143, 20);
		contentPanel.add(txtRetiro);
		txtRetiro.setEditable(false);
		txtRetiro.setColumns(10);
		
		JLabel lblAlumno = new JLabel("C\u00F3digo de Alumno");
		lblAlumno.setBounds(33, 100, 111, 14);
		contentPanel.add(lblAlumno);
		
		txtAlumno = new JTextField();
		txtAlumno.setBounds(154, 97, 143, 20);
		contentPanel.add(txtAlumno);
		txtAlumno.setEditable(false);
		txtAlumno.setColumns(10);
		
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
		modelo.addColumn("NÚMERO DE RETIRO");
		modelo.addColumn("CÓDIGO DE ALUMNO");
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
	ArregloAlumno aa = new ArregloAlumno();
	ArregloRetiro ar = new ArregloRetiro();
	ArregloMatricula am = new ArregloMatricula();
	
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
				ar.actualizarArchivo();
				
		}
	}
		
		protected void actionPerformedBtnOpciones(ActionEvent arg0) {
			txtRetiro.setText("");
			txtAlumno.setText("");
			txtCurso.setText("");
			txtRetiro.setText("");	
			txtRetiro.setEditable(false);
			habilitarEntradas(false);
			habilitarBotones(true);
		}
		protected void actionPerformedBtnAdicionar(ActionEvent arg0) {
			tipoOperacion = ADICIONAR;
			txtRetiro.setText("" + ar.codigoCorrelativoRetiro());
			habilitarEntradas(true);
			habilitarBotones(false);
			txtAlumno.requestFocus();
		}
		protected void actionPerformedBtnConsultar(ActionEvent arg0) {
			tipoOperacion = CONSULTAR;
			txtRetiro.setEditable(true);
			habilitarBotones(false);
			txtRetiro.requestFocus();
		}
		protected void actionPerformedBtnModificar(ActionEvent arg0) {
			tipoOperacion = MODIFICAR;
			txtRetiro.setEditable(true);
			habilitarBotones(false);
			txtRetiro.requestFocus();
		}
		
		/*void listar(){
			int posFila = 0;
			if (modelo.getRowCount() > 0)
				posFila = tblTable.getSelectedRow();
			if (modelo.getRowCount() == am.tamanio() - 1)
				posFila = am.tamanio() - 1;
			if (posFila == am.tamanio())
				posFila --;
			modelo.setRowCount(0);
			Matricula m;
			for (int j=0; j<am.tamanio(); j++) {
				m = am.obtener(j);
				Alumno a=aa.buscar(m.getCodigoAlumno());
				Cursos c=ac.buscar(m.getCodigoCurso());
				Object[] fila = { m.getCodigoMatricula(),
						          m.getCodigoAlumno(),
						          m.getCodigoCurso(),
						          a.getNombres()+" "+a.getApellidos(),
						          c.getNombre(),};
									
				modelo.addRow(fila);
			}
			if (am.tamanio() > 0)
				tblTable.getSelectionModel().setSelectionInterval(posFila, posFila);
		}*/
		void listar() {
	        int posFila = 0;
	        if (modelo.getRowCount() > 0)
	            posFila = tblTable.getSelectedRow();
	        if (modelo.getRowCount() == ar.tamanio() - 1)
	            posFila = ar.tamanio() - 1;
	        if (posFila == ar.tamanio())
	            posFila--;
	        modelo.setRowCount(0);
	        Retiro r;       
	        for (int j = 0; j < ar.tamanio(); j++) {
	            r = ar.obtener(j);
	            Alumno a = aa.buscar(r.getCodigoAlumno());
				
	            Cursos c = ac.buscar(r.getCodigoCurso());
	            Object[] fila = { r.getCodigoRetiro(), 
	                    r.getCodigoAlumno(), 
	                    r.getCodigoCurso(),
	                    a.getNombres()+" "+a.getApellidos(),//PROBLEMAS
	                    c.getNombre(),};
	            modelo.addRow(fila);
	            
				} 
	        
	        if (ar.tamanio() > 0)
	            tblTable.getSelectionModel().setSelectionInterval(posFila, posFila);
	        
		}
		
		void adicionarRetiro() {
			int codigoRetiro = leerCodigoRetiro();
			int codigoAlumno = leerCodigoAlumno();
			int codigoCurso = leerCodigoCurso();
	                	Alumno a = aa.buscar(codigoAlumno);
	                	Cursos c = ac.buscar(codigoCurso);
	                	Matricula m = am.buscarMatriculado(codigoAlumno, codigoCurso);
	                	if(a!=null) {
	                		if (c!= null) {
	                        if (am.buscarMatriculado(codigoAlumno, codigoCurso) != null) {
	                        	if(ar.buscarRetirado(codigoAlumno, codigoCurso) == null) {
	                        	am.eliminar(m);
	                            Retiro nueva = new Retiro(codigoRetiro, codigoAlumno, codigoCurso);
	                            ar.adicionar(nueva);
	                            listar();
	                            mensajeExito("ALUMNO RETIRADO EXITOSAMENTE");
	                            a.setEstado(2);
	                            aa.actualizarArchivoAlumnos();
	                            ar.actualizarArchivo();
	                            txtRetiro.setText("" + ar.codigoCorrelativoRetiro());
	                            txtAlumno.setText("");
	                            txtCurso.setText("");
	                            txtAlumno.requestFocus();
	                        	}
	                        } else {
	                            mensaje("El alumno no se encuentra matriculado en ningun curso");
	                            limpiar();
	                            txtAlumno.requestFocus();
	                        }
	                        } else 
	                        	error("El código del Curso no existe", txtCurso);
	                        } else {
	                        	error("El código del Alumno no existe", txtAlumno);
	                        }
	                        	
	    }
		
		void consultarRetiro() {
			try {
				int codigoRetiro = leerCodigoRetiro();
				Retiro r = ar.buscar(codigoRetiro);

				if (r != null) {
					txtAlumno.setText("" + r.getCodigoAlumno());
					txtCurso.setText("" + r.getCodigoCurso());
					if (tipoOperacion == MODIFICAR) {
						habilitarEntradas(true);
						txtRetiro.setEditable(false);
						btnBuscar.setEnabled(false);
						btnOK.setEnabled(true);
						txtAlumno.requestFocus();
					}
				}
			}
			catch (Exception e) {
				error("Ingrese CÓDIGO correcto", txtRetiro);
			}
		}
		
		void modificarRetiro() {
			try {
	            int codigoRetiro = leerCodigoRetiro();
	            Retiro r = ar.buscar(codigoRetiro);
	            if (r != null) {
	                int codigoAlumno = leerCodigoAlumno();
	                Alumno a = aa.buscar(codigoAlumno);
	                if (a != null) {
	                	try {
	                	int codigoCurso = leerCodigoCurso();
	                	Cursos c = ac.buscar(codigoCurso);
	                	if(c != null) {
	                                r.setCodigoAlumno(codigoAlumno);
	                                r.setCodigoCurso(codigoCurso);
	                                ar.actualizarArchivo();
	                                limpiar();
	                                listar();
	                                mensajeExito("DATOS MODIFICADOS EXITOSAMENTE");
	                                txtAlumno.requestFocus();
	                	}else
	                		error("El código del Curso no existe", txtCurso);
	                	} catch (Exception e){
	                		error("Ingrese Código correcto", txtCurso);
	                	}
	                } else
	                    error("El código de Alumno no existe", txtAlumno);
	            } else
	                error("El código " + codigoRetiro + " no existe", txtRetiro);
	        } catch (Exception e) {
	            error("Ingrese CÓDIGO del Retiro", txtRetiro);
	        }
	    }
		//==================================================================
		
		void habilitarEntradas(boolean sino) {
			txtAlumno.setEditable(sino);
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
	        txtRetiro.setText("");
	        txtAlumno.setText("");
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
		
		int leerCodigoRetiro(){
			return Integer.parseInt(txtRetiro.getText().trim());
		}
		int leerCodigoAlumno(){
			return Integer.parseInt(txtAlumno.getText().trim());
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
