package gui;
import arreglos.ArregloAlumno;
import arreglos.ArregloCurso;
import arreglos.ArregloMatricula;
import clases.Alumno;
import clases.Cursos;
import clases.Matricula;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class DlgAlumnosMatriculados extends JDialog implements ActionListener, KeyListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JTextArea txtS;
	private JButton btnConsultar;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtCodigoAlumno;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgAlumnosMatriculados dialog = new DlgAlumnosMatriculados();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgAlumnosMatriculados() {
		setBounds(100, 100, 543, 480);
		setTitle("CONSULTA - ALUMNOS MATRICULADOS");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblCodigoAlumno = new JLabel("C\u00F3digo del Alumno");
		lblCodigoAlumno.setBounds(27, 25, 95, 14);
		contentPanel.add(lblCodigoAlumno);
		
		txtCodigoAlumno = new JTextField();
		txtCodigoAlumno.addKeyListener(this);
		txtCodigoAlumno.setBounds(143, 22, 86, 20);
		contentPanel.add(txtCodigoAlumno);
		txtCodigoAlumno.setColumns(10);
		
		soloNumeros(txtCodigoAlumno);
		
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

	//Declaración global
		ArregloAlumno aa = new ArregloAlumno();
		ArregloCurso ac = new ArregloCurso();
		ArregloMatricula am = new ArregloMatricula();

		public void actionPerformed(ActionEvent arg0) {
			if (arg0.getSource() == btnConsultar) {
				actionPerformedBtnConsultar(arg0);
			}
		}
		
		protected void actionPerformedBtnConsultar(ActionEvent arg0) {
			int codigoAlumno = leerCodigoAlumno();
			Alumno a = aa.buscar(codigoAlumno);
			if(a != null){
				txtS.setText("");
				listar(codigoAlumno);
			}
			else
				error("Ingrese un CODIGO válido", txtCodigoAlumno);
		}
		
		void imprimir(){
			imprimir("");
		}
		
		void listar(int codigoAlumno){
			Alumno a = aa.buscar(leerCodigoAlumno());
			imprimir("Alumno               : " + a.getCodigoAlumno());
			imprimir("Nombres              : " + a.getNombres());
			imprimir("Apellidos            : " + a.getApellidos());
			imprimir("DNI                  : " + a.getDni());
			imprimir("Celular              : " + a.getTelefono());
			imprimir("Estado               : " + a.getEstado());
			Matricula m = am.buscarAlumno(leerCodigoAlumno());
            Cursos c = ac.buscar(m.getCodigoCurso());
            for (int i = 0; i < am.tamanio(); i++) {
                if (am.obtener(i).getCodigoAlumno() == codigoAlumno) {
                    c = ac.buscar(am.obtener(i).getCodigoCurso());
			imprimir("");
			imprimir("Asignatura           : " + c.getNombre());
			imprimir("Cantidad de horas    : " + c.getHoras());
                }
            }
		}
		
		/*******************************************************************/

		//Métodos tipo void (con parámetros)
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
		
		int leerCodigoAlumno(){
			return Integer.parseInt(txtCodigoAlumno.getText().trim());
		}
		
		//Métodos que validan los caracteres ingresados
		public void soloNumeros(JTextField a){
			a.addKeyListener(new KeyAdapter(){
				public void keyTyped(KeyEvent e){
					char c=e.getKeyChar();
					if(!Character.isDigit(c)){
						e.consume();
					}
				}
			});
		}
		
		public void keyPressed(KeyEvent e) {
		}
		
		public void keyReleased(KeyEvent e) {
		}
		
		public void keyTyped(KeyEvent e) {
			if (e.getSource() == txtCodigoAlumno) {
				keyTypedTxtCodigo(e);
			}
		}
		
		protected void keyTypedTxtCodigo(KeyEvent e) {
			if(txtCodigoAlumno.getText().length() >= 4){
				e.consume();
			}
		}
	public void setLocationRelativeTo(ActionListener actionListener) {
		// TODO Auto-generated method stub
		
	}
}
