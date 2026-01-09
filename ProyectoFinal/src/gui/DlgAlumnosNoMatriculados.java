package gui;


import arreglos.ArregloAlumno;



import clases.Alumno;


import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class DlgAlumnosNoMatriculados extends JDialog implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JTextArea txtS;
	private JButton btnConsultar;
	private final JPanel contentPanel = new JPanel();


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DlgAlumnosNoMatriculados dialog = new DlgAlumnosNoMatriculados();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 * @return 
	 */
	public DlgAlumnosNoMatriculados() {
		setBounds(100, 100, 543, 480);
		setTitle("REPORTE - ALUMNOS NO MATRICULADOS");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(178, 24, 120, 23);
		contentPanel.add(btnConsultar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(27, 73, 477, 346);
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
	//======================================================

    ArregloAlumno ad = new ArregloAlumno();

    //======================================================

    protected void actionPerformedBtnConsultar(ActionEvent arg0) {
        Alumno a ;
        imprimir(" -------------------");
        imprimir("  DATOS DEL ALUMNO");
        imprimir(" -------------------");

        for (int i = 0; i < ad.tamanio(); i++) {
            a = ad.obtener(i);
            if (a.getEstado() == 0) {
        imprimir("  Código Docente : " + a.getCodigoAlumno());
        imprimir("  Nombres        : " + a.getNombres());
        imprimir("  Apellidos      : " + a.getApellidos());
        imprimir("  DNI            : " + a.getDni());
        imprimir("  Celular        : " + a.getTelefono());
        imprimir("  Estado         : " + a.getEstado());
        imprimir("");
            }
        }

    }

    //===================================================================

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

	public void setLocationRelativeTo(ActionListener actionListener) {
		// TODO Auto-generated method stub
		
	}
}
