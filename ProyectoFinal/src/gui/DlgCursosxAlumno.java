package gui;
import arreglos.ArregloAlumno;
import arreglos.ArregloCurso;
import arreglos.ArregloMatricula;
import arreglos.ArregloRetiro;
import clases.Cursos;
import clases.Alumno;
import clases.Matricula;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class DlgCursosxAlumno extends JDialog implements ActionListener{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JTextArea txtS;
	private JButton btnConsultar;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtCodigo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgCursosxAlumno dialog = new DlgCursosxAlumno();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgCursosxAlumno() {
		setBounds(100, 100, 543, 480);
		setTitle("CONSULTA - CURSO");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblCodigoAlumno = new JLabel("C\u00F3digo del Alumno");
		lblCodigoAlumno.setBounds(27, 25, 95, 14);
		contentPanel.add(lblCodigoAlumno);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(143, 22, 86, 20);
		contentPanel.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(327, 21, 120, 23);
		contentPanel.add(btnConsultar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(27, 99, 477, 320);
		contentPanel.add(scrollPane);
		
		txtS = new JTextArea();
		txtS.setFont(new Font("Monospaced", Font.PLAIN, 14));
		scrollPane.setViewportView(txtS);
		btnConsultar.addActionListener(this);
		
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnConsultar) {
			actionPerformedBtnConsultar(arg0);
		}
	}
	
	//=================================================================
	
		ArregloAlumno aa = new ArregloAlumno();
		ArregloCurso ac = new ArregloCurso();
		ArregloMatricula am = new ArregloMatricula();
		ArregloRetiro ar = new ArregloRetiro();
		
		//==================================================================
		
		protected void actionPerformedBtnConsultar(ActionEvent arg0) {
			try {
				int codigoCurso = leerCodigoCurso();
				Cursos c = ac.buscar(codigoCurso);
				if (c != null) {
					txtS.setText("");

					listar(codigoCurso);
				} else
					error("CÓDIGO NO REGISTRADO", txtCodigo);
			} catch (Exception e) {

				mensaje("Introduzca codigo de curso");
			}
		}

		//==================================================================
		
		void listar(int codigoCurso){
			try {
				Cursos c = ac.buscar(leerCodigoCurso());
				imprimir(" ----------------------------");
				imprimir("  ESPECIFICACIONES DEL CURSO");
				imprimir(" ----------------------------");
				imprimir("  Código del Curso     : " + c.getCodigoCurso());
				imprimir("  Asignatura           : " + c.getNombre());
				imprimir("  Cantidad de horas    : " + c.getHoras());
				imprimir("");
				imprimir(" ----------------------");
				imprimir("  ALUMNOS MATRICULADOS");
				imprimir(" ----------------------");
				Matricula m = am.buscarCurso(leerCodigoCurso());
				Alumno a = aa.buscar(m.getCodigoAlumno());
				for (int i = 0; i < am.tamanio(); i++) {
					if (am.obtener(i).getCodigoCurso() == codigoCurso) {
						a = aa.buscar(am.obtener(i).getCodigoAlumno());
						imprimir("");
						imprimir("  Código Matrícula : " + m.getCodigoMatricula());
						imprimir("  Código Alumno    : " + a.getCodigoAlumno());
						imprimir("  Nombres          : " + a.getNombres());
						imprimir("  Apellidos        : " + a.getApellidos());
						imprimir("  DNI              : " + a.getDni());
						imprimir("  Celular          : " + a.getTelefono());
					}
				}
			} catch (Exception e) {
				limpiar();
				error("Ningún alumno se encuentra matriculado en este curso", txtCodigo);
			}
		}
			
		//==================================================================
		
		void imprimir(String s){
			txtS.append(s + "\n"); 
		}
		
		void mensaje(String s) {
			JOptionPane.showMessageDialog(this, s, "Información", 0);
		}
		
		void error(String s, JTextField txt) {
			mensaje(s);
			txt.setText("");
			txt.requestFocus();
		}
		
		int leerCodigoCurso(){
			return Integer.parseInt(txtCodigo.getText().trim());
		}
		
		void limpiar() {
			txtS.setText("");
		}


			public void setLocationRelativeTo(ActionListener actionListener) {
				// TODO Auto-generated method stub
				
			}
	}


