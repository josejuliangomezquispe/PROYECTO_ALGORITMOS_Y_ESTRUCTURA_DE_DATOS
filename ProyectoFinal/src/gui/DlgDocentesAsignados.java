package gui;

import arreglos.ArregloCurso;
import arreglos.ArregloDocente;
import arreglos.ArregloAsignaciones;

import clases.Cursos;
import clases.Docente;
import clases.Asignacion;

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

public class DlgDocentesAsignados extends JDialog implements ActionListener, KeyListener {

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
			DlgDocentesAsignados dialog = new DlgDocentesAsignados();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DlgDocentesAsignados() {
		setBounds(100, 100, 543, 480);
		setTitle("CONSULTA - DOCENTES ASIGNADOS ");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblCodigoAlumno = new JLabel("C\u00F3digo del Docente");
		lblCodigoAlumno.setBounds(27, 25, 120, 14);
		contentPanel.add(lblCodigoAlumno);
		
		txtCodigoAlumno = new JTextField();
		txtCodigoAlumno.addKeyListener(this);
		txtCodigoAlumno.setBounds(189, 22, 86, 20);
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
		ArregloDocente ad = new ArregloDocente();
		ArregloCurso ac = new ArregloCurso();
		ArregloAsignaciones ars = new ArregloAsignaciones();

		public void actionPerformed(ActionEvent arg0) {
			if (arg0.getSource() == btnConsultar) {
				actionPerformedBtnConsultar(arg0);
			}
		}
		
		protected void actionPerformedBtnConsultar(ActionEvent arg0) {
			int codigoDocente = leerCodigoDocente();
			Docente d = ad.buscar(codigoDocente);
			if(d != null){
				txtS.setText("");
				listar(codigoDocente);
			}
			else
				error("Ingrese un CODIGO válido", txtCodigoAlumno);
		}
		
		void imprimir(){
			imprimir("");
		}
		
		void listar(int codigoAlumno){
			Docente d = ad.buscar(leerCodigoDocente());
			imprimir("Alumno               : " + d.getCodigoDocente());
			imprimir("Nombres              : " + d.getNombres());
			imprimir("Apellidos            : " + d.getApellidos());
			imprimir("DNI                  : " + d.getDni());
			imprimir("Celular              : " + d.getTelefono());
			imprimir("Estado               : " + d.getCategoria());
			Asignacion as = ars.buscarDocente(leerCodigoDocente());
            Cursos c = ac.buscar(as.getCodigoCurso());
            for (int i = 0; i < ars.tamanio(); i++) {
                if (ars.obtener(i).getCodigoDocente() == codigoAlumno) {
                    c = ac.buscar(ars.obtener(i).getCodigoCurso());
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
		
		int leerCodigoDocente(){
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
