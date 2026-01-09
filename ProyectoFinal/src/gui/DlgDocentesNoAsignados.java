package gui;


import arreglos.ArregloDocente;



import clases.Docente;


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

public class DlgDocentesNoAsignados extends JDialog implements ActionListener {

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
			DlgDocentesNoAsignados dialog = new DlgDocentesNoAsignados();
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
	public DlgDocentesNoAsignados() {
		setBounds(100, 100, 543, 480);
		setTitle("REPORTE - DOCENTES NO ASIGNADOS");
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(172, 24, 120, 23);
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
	//======================================================

    ArregloDocente ad = new ArregloDocente();

    //======================================================

    protected void actionPerformedBtnConsultar(ActionEvent arg0) {
        Docente d ;
        imprimir(" -------------------");
        imprimir("  DATOS DEL DOCENTE");
        imprimir(" -------------------");

        for (int i = 0; i < ad.tamanio(); i++) {
            d = ad.obtener(i);
            if (d.getCategoria() == 0) {
        imprimir("  Código Docente : " + d.getCodigoDocente());
        imprimir("  Nombres        : " + d.getNombres());
        imprimir("  Apellidos      : " + d.getApellidos());
        imprimir("  DNI            : " + d.getDni());
        imprimir("  Celular        : " + d.getTelefono());
        imprimir("  Estado         : " + d.getCategoria());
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


