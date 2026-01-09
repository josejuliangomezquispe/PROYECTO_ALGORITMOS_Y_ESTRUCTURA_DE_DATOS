package gui;

import arreglos.ArregloAlumno;
import clases.Alumno;

import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class DlgAlumno extends JDialog implements ActionListener {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JLabel lblCodigo;
	private JLabel lblNombre;
	private JLabel lblApellido;
	private JLabel lblDni;
	private JLabel lblEstatura;
	private JTextField txtCodigo;
	private JTextField txtNombre;
	private JTextField txtDni;
	private JTextField txtTelefono;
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
	private JTextField txtApellido;
	private JComboBox<String> cboEstado;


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
					DlgAlumno dialog = new DlgAlumno();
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
	public DlgAlumno() {
		setResizable(false);
		setTitle("MANTENIMIENTO | ALUMNOS");
		setBounds(100, 100, 810, 610);
		getContentPane().setLayout(null);
		
		lblCodigo = new JLabel("C\u00F3digo");
		lblCodigo.setBounds(10, 10, 110, 23);
		getContentPane().add(lblCodigo);
		
		lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(10, 35, 70, 23);
		getContentPane().add(lblNombre);
	
		lblApellido = new JLabel("Apellido");
		lblApellido.setBounds(10, 60, 70, 23);
		getContentPane().add(lblApellido);
		
		lblDni = new JLabel("DNI");
		lblDni.setBounds(10, 85, 70, 23);
		getContentPane().add(lblDni);
		
		lblEstatura = new JLabel("Telefono");
		lblEstatura.setBounds(10, 110, 70, 23);
		getContentPane().add(lblEstatura);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(90, 10, 86, 23);
		getContentPane().add(txtCodigo);
		txtCodigo.setEditable(false);
		txtCodigo.setColumns(10);

		txtNombre = new JTextField();
		txtNombre.setBounds(90, 35, 251, 23);
		getContentPane().add(txtNombre);
		txtNombre.setEditable(false);
		txtNombre.setColumns(10);

		txtDni = new JTextField();
		txtDni.setBounds(90, 85, 86, 23);
		getContentPane().add(txtDni);
		txtDni.setEditable(false);
		txtDni.setColumns(10);
		
		txtTelefono = new JTextField();
		txtTelefono.setBounds(90, 110, 86, 23);
		getContentPane().add(txtTelefono);
		txtTelefono.setEditable(false);
		txtTelefono.setColumns(10);
		
		btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(this);
		btnBuscar.setEnabled(false);
		btnBuscar.setBounds(240, 10, 101, 23);
		getContentPane().add(btnBuscar);

		btnOK = new JButton("OK");
		btnOK.addActionListener(this);
		btnOK.setEnabled(false);
		btnOK.setBounds(365, 10, 100, 23);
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
		scrollPane.setBounds(10, 170, 775, 390);
		getContentPane().add(scrollPane);
		
		tblPersona = new JTable();
		tblPersona.setFillsViewportHeight(true);
		scrollPane.setViewportView(tblPersona);

		modelo = new DefaultTableModel();
		modelo.addColumn("CÓDIGO");
		modelo.addColumn("NOMBRE");
		modelo.addColumn("APELLIDO");
		modelo.addColumn("DNI");
		modelo.addColumn("TELÉFONO");
		modelo.addColumn("ESTADO");
		tblPersona.setModel(modelo);
		
		txtApellido = new JTextField();
		txtApellido.setEditable(false);
		txtApellido.setColumns(10);
		txtApellido.setBounds(90, 61, 251, 23);
		getContentPane().add(txtApellido);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setBounds(240, 114, 62, 14);
		getContentPane().add(lblEstado);
		
		cboEstado = new JComboBox<String>();
        cboEstado.setModel(new DefaultComboBoxModel<String>(new String[] {"Registrado", "Matriculado", "Retirado"}));
        cboEstado.setEnabled(false);
        cboEstado.setBounds(309, 108, 128, 26);
        getContentPane().add(cboEstado);
		
		ajustarAnchoColumnas();
		listar();
	}
	
	//  Declaración global
	ArregloAlumno aa = new ArregloAlumno();
		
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
		consultarAlumno();
	}
	protected void actionPerformedBtnOK(ActionEvent arg0) {
		switch (tipoOperacion) {
			case ADICIONAR:
				adicionarAlumno();
				break;
			case CONSULTAR:
				consultarAlumno();
				break;
			case MODIFICAR:
				modificarAlumno();
				aa.actualizarArchivoAlumnos();
				break;
			case ELIMINAR:
				eliminarAlumno();
		}
	}
	protected void actionPerformedBtnOpciones(ActionEvent arg0) {
		txtCodigo.setText("");
		txtNombre.setText("");
		txtApellido.setText("");
		txtDni.setText("");
		txtTelefono.setText("");	
		txtCodigo.setEditable(false);
		habilitarEntradas(false);
		habilitarBotones(true);
	}
	protected void actionPerformedBtnAdicionar(ActionEvent arg0) {
		tipoOperacion = ADICIONAR;
		txtCodigo.setText("" + aa.codigoCorrelativo());
		habilitarEntradas(true);
		habilitarBotones(false);
		txtNombre.requestFocus();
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
		tcm.getColumn(4).setPreferredWidth(anchoColumna(10));  // telefono
	}
	void listar() {
	Alumno x;
		modelo.setRowCount(0);
		for (int i=0; i<aa.tamanio(); i++) {
			x = aa.obtener(i);
			Object[] fila = { x.getCodigoAlumno(),
					          x.getNombres(),
					          x.getApellidos(),
					          x.getDni(),
					          x.getTelefono(),
					          enTextoEstado(x.getEstado()),};
			modelo.addRow(fila);
		}
	}
	void adicionarAlumno() {
		int codigo = leerCodigo();
        String nombre = leerNombre();
       
        if (nombre.length() > 0) {
            String apellido = leerApellido();
            if (apellido.length() > 0) {
                String telefono = leerTelefono();
                if (telefono.length() > 0) {
                    String dni = leerDni();
                    if (dni.length() > 0) {
                        if (aa.buscarDNI(dni) == null) {
                        	 int estado = leerEstado();
                            Alumno nueva = new Alumno(codigo, estado, nombre, apellido, telefono, dni);
                            aa.adicionar(nueva);
                            listar();
                            mensaje("ALUMNO REGISTRADO EXITOSAMENTE");
                            txtCodigo.setText("" + aa.codigoCorrelativo());
                            txtNombre.setText("");
                            txtApellido.setText("");
                            txtDni.setText("");
                            txtTelefono.setText("");
                            txtNombre.requestFocus();
                        } else
                            error("El DNI " + dni + " ya existe", txtDni);
                    }else
                        error("Ingrese DNI correcto", txtDni);
                } else
                    error("Ingrese CELULAR correcto", txtTelefono);
            } else
                error("Ingrese APELLIDO correcto", txtApellido);
        } else
            error("Ingrese NOMBRE correcto", txtNombre);
    }
	void consultarAlumno() {
		try {
			int codigo = leerCodigo();
			Alumno x = aa.buscar(codigo);
			if (x != null) {
				txtNombre.setText(x.getNombres());
				txtApellido.setText(x.getApellidos());
				txtDni.setText(x.getDni());
				txtTelefono.setText("" + x.getTelefono());
				if (tipoOperacion == MODIFICAR) {
					habilitarEntradas(true);
					txtCodigo.setEditable(false);
					btnBuscar.setEnabled(false);
					btnOK.setEnabled(true);
					txtNombre.requestFocus();
				}
				if (tipoOperacion == ELIMINAR) {
					txtCodigo.setEditable(false);
					btnBuscar.setEnabled(false);
					btnOK.setEnabled(true);
				}
			}
			else
				error("El código " + codigo + " no existe", txtCodigo);
		}
		catch (Exception e) {
			error("Ingrese CÓDIGO correcto", txtCodigo);
		}
	}
	void modificarAlumno() {
        try {
            int codigo = leerCodigo();
            Alumno x = aa.buscar(codigo);
            if (x != null) {
                String nombre = leerNombre();
                if (nombre.length() > 0) {
                    String apellido = leerApellido();
                    if (apellido.length() > 0) {
                        String telefono = leerTelefono();
                        if (telefono.length() > 0) {
                            String dni = leerDni();
                            if (dni.length() > 0) {
                                x.setNombres(nombre);
                                x.setApellidos(apellido);
                                x.setDni(dni);
                                x.setTelefono(telefono);
                                aa.actualizarArchivoAlumnos();
                                listar();
                                mensaje("DATOS MODIFICADOS EXITOSAMENTE");
                                txtNombre.requestFocus();
                            } else
                                error("Ingrese DNI correcto", txtDni);
                        } else
                            error("Ingrese TELEFONO correcto", txtTelefono);
                    } else
                        error("Ingrese APELLIDO correcto", txtApellido);
                } else
                    error("Ingrese NOMBRE correcto", txtNombre);
            } else
                error("El código " + codigo + " no existe", txtCodigo);
        } catch (Exception e) {
            error("Ingrese CÓDIGO", txtCodigo);
        }
    }
	void eliminarAlumno() {
		try {
			int codigo = leerCodigo();
			Alumno x = aa.buscar(codigo);
			if (x != null) {
				int ok = confirmar("¿ Desea eliminar el registro ?");
				if (ok == 0) {
					aa.eliminar(x);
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
		txtNombre.setEditable(sino);
		txtApellido.setEditable(sino);
			txtDni.setEditable(sino);
		txtTelefono.setEditable(sino);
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
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtTelefono.setText("");
    }
	void mensaje(String s) {
		JOptionPane.showMessageDialog(this, s, "Información", 0);
	}
	void error(String s, JTextField txt) {
		mensaje(s);
		txt.setText("");
		txt.requestFocus();
	}
	//  Métodos que retornan valor (sin parámetros)
	int leerCodigo() {
		return Integer.parseInt(txtCodigo.getText().trim());
	}
	String leerNombre() {
		return txtNombre.getText().trim();
	}
	String leerApellido() {
		return txtApellido.getText().trim();
	}
	String leerDni() {
		return txtDni.getText().trim();
	}
	String leerTelefono() {
		return txtTelefono.getText().trim();
	}
	String enTextoEstado(int i) {
			return cboEstado.getItemAt(i);
	    }
	int leerEstado() {	        
			return cboEstado.getSelectedIndex();
	    }
	
	/*int leerPosEstado() {
		return cboEstadoCivil.getSelectedIndex();
	}*/
	//  Métodos que retornan valor (con parámetros)
	int anchoColumna(int porcentaje) {
		return porcentaje * scrollPane.getWidth() / 100;
	}
	/*String enTextoEstadoCivil(int i) {
		return cboEstadoCivil.getItemAt(i);
	}*/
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