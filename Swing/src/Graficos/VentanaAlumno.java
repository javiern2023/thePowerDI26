package Graficos;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import BaseDatos.GestionBD;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import java.awt.Toolkit;

public class VentanaAlumno extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnSalir;
	private JTable table;
	private JComboBox cbMaterias;
	private Logeo lg;
	private DefaultTableModel modelo = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaAlumno frame = new VentanaAlumno();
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
	public VentanaAlumno() {
		setTitle("VENTANA ALUMNO");
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaAlumno.class.getResource("/Imagenes/logo.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 490, 319);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnSalir = new JButton("SALIR");
		btnSalir.addActionListener(this);
		btnSalir.setBounds(375, 234, 89, 23);
		contentPane.add(btnSalir);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setBounds(10, 61, 454, 162);
		contentPane.add(scrollPane);
		
		table = new JTable();
		modelo.addColumn("NOMBRE");
		modelo.addColumn("NOTA");
		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		cbMaterias = new JComboBox();
		cbMaterias.addActionListener(this);
		cbMaterias.setBounds(10, 28, 203, 22);
		cargarMaterias();
		contentPane.add(cbMaterias);

	}

	private void cargarMaterias() {
		GestionBD gbd = new GestionBD();

	    int idUsuario = Logeo.usuarioLogueadoId;

	    ArrayList<String> materias = gbd.obtenerMateriasPorAlumno(idUsuario);

	    cbMaterias.addItem("Selecciona una opción");
	    cbMaterias.addItem("Todas");

	    for (String m : materias) {
	        cbMaterias.addItem(m);
	    }
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		Object ob = e.getSource();
		if (ob.equals(btnSalir)) {
			lg = new Logeo();
			lg.setVisible(true);
			this.dispose();
		}
		if(ob.equals(cbMaterias)) {
		    cargarTablaAlumno();
		}
	}
	
	private void cargarTablaAlumno() {

	    modelo.setRowCount(0);

	    String materiaSeleccionada = (String) cbMaterias.getSelectedItem();

	    GestionBD gbd = new GestionBD();

	    int idAlumno = Logeo.usuarioLogueadoId;

	    ArrayList<String[]> datos = gbd.obtenerMateriasYNotasAlumno(idAlumno, materiaSeleccionada);

	    for (String[] fila : datos) {
	        modelo.addRow(fila);
	    }
	}
	
}
