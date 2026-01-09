package gui;

import java.awt.EventQueue;
import java.awt.Frame;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.ImageIcon;
import javax.swing.JSeparator;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class MenuPrincipal extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4744288973803728890L;
	private JPanel contentPane;
	private JMenuItem mntmNewMenuItem_5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuPrincipal frame = new MenuPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuPrincipal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\claud\\OneDrive\\Escritorio\\Ciclo 2 - algoritmia\\ProyectoFinal\\Iconos\\colegio.png"));
		setTitle("Sistema de Matricula :: Instituto CIBERTEC");
		this.setExtendedState(Frame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 649, 383);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("Mantenimiento");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Docentes");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgDocente dlgdoc = new DlgDocente();
				dlgdoc.setLocationRelativeTo(this);
				dlgdoc.setVisible(true);
			}
		});
		mntmNewMenuItem_1.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\Docente.png"));
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JSeparator separator = new JSeparator();
		mnNewMenu.add(separator);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Alumnos");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgAlumno dlgalu = new DlgAlumno();
				dlgalu.setLocationRelativeTo(this);
				dlgalu.setVisible(true);
			}
		});
		mntmNewMenuItem.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\Alumnos.png"));
		mnNewMenu.add(mntmNewMenuItem);
		
		JSeparator separator_1 = new JSeparator();
		mnNewMenu.add(separator_1);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Curso");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgCurso dlgcu = new DlgCurso();
				dlgcu.setLocationRelativeTo(this);
				dlgcu.setVisible(true);
			}
		});
		mntmNewMenuItem_3.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\Cursos.png"));
		mnNewMenu.add(mntmNewMenuItem_3);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Salir de  la aplicaci\u00F3n");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		mntmNewMenuItem_2.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\Salir.png"));
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_1 = new JMenu("Procesos");
		menuBar.add(mnNewMenu_1);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Procesos de Matricula");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgProcesos dlgpro = new DlgProcesos();
				dlgpro.setLocationRelativeTo(this);
				dlgpro.setVisible(true);
			}
		});
		mntmNewMenuItem_4.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\Matricula.png"));
		mnNewMenu_1.add(mntmNewMenuItem_4);
		
		JSeparator separator_2 = new JSeparator();
		mnNewMenu_1.add(separator_2);
		
		mntmNewMenuItem_5 = new JMenuItem("Retiros");
		mntmNewMenuItem_5.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\RetiroTemporal.png"));
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgRetiro dlgrep = new DlgRetiro();
				dlgrep.setLocationRelativeTo(this);
				dlgrep.setVisible(true);
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_5);
		
		JMenu mnNewMenu_5 = new JMenu("Asignaciones");
		menuBar.add(mnNewMenu_5);
		
		JMenuItem mntmNewMenuItem_7 = new JMenuItem("Docente por Curso");
		mntmNewMenuItem_7.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\DocentexCurso.png"));
		mntmNewMenuItem_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgAsignaciones dlgasignaciones = new DlgAsignaciones();
				dlgasignaciones.setLocationRelativeTo(this);
				dlgasignaciones.setVisible(true);
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_7);
		
		JMenu mnNewMenu_3 = new JMenu("Reportes");
		menuBar.add(mnNewMenu_3);
		
		JMenuItem mntmNewMenuItem_9 = new JMenuItem("Cursos por Alumnos");
		mntmNewMenuItem_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgCursosxAlumno dlgcxa = new DlgCursosxAlumno();
				dlgcxa.setLocationRelativeTo(this);
				dlgcxa.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_9);
		
		JMenuItem mntmNewMenuItem_8 = new JMenuItem("Docentes Asignados");
		mntmNewMenuItem_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgDocentesAsignados dlgda = new DlgDocentesAsignados();
				dlgda.setLocationRelativeTo(this);
				dlgda.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_8);
		
		JSeparator separator_4 = new JSeparator();
		mnNewMenu_3.add(separator_4);
		
		JMenuItem mntmNewMenuItem_10 = new JMenuItem("Alumnos Matriculados");
		mntmNewMenuItem_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgAlumnosMatriculados dlgam = new DlgAlumnosMatriculados();
				dlgam.setLocationRelativeTo(this);
				dlgam.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_10);
		
		JSeparator separator_5 = new JSeparator();
		mnNewMenu_3.add(separator_5);
		
		JMenuItem mntmNewMenuItem_11 = new JMenuItem("Docente sin Asignaciones");
		mntmNewMenuItem_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgDocentesNoAsignados dlgdna = new DlgDocentesNoAsignados();
				dlgdna.setLocationRelativeTo(this);
				dlgdna.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_11);
		
		JMenuItem mntmNewMenuItem_12 = new JMenuItem("Alumnos no Matriculados");
		mntmNewMenuItem_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgAlumnosNoMatriculados dlganm = new DlgAlumnosNoMatriculados();
				dlganm.setLocationRelativeTo(this);
				dlganm.setVisible(true);
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_12);
		
		JMenu mnNewMenu_4 = new JMenu("Ayuda");
		menuBar.add(mnNewMenu_4);
		
		JMenuItem mntmNewMenuItem_13 = new JMenuItem("Acerca de ");
		mntmNewMenuItem_13.setIcon(new ImageIcon("C:\\Users\\User\\Desktop\\lo que sea\\ProyectoFinal\\Iconos\\acerca-de.png"));
		mntmNewMenuItem_13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DlgAcercaDe dlgacercade = new DlgAcercaDe();
				dlgacercade.setLocationRelativeTo(this);
				dlgacercade.setVisible(true);
			}
		});
		mnNewMenu_4.add(mntmNewMenuItem_13);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
	}
}
