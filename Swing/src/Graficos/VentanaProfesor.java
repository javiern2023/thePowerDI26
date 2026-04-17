package Graficos;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import BaseDatos.GestionBD;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import java.awt.Toolkit;

public class VentanaProfesor extends JFrame implements ActionListener, FocusListener{

	private JPanel contentPane;
	private JButton btnVolver;
	private JTable table;
	private Logeo pv;
	private JButton btnGuardar;
	//private DefaultTableModel modelo = new DefaultTableModel();
	private DefaultTableModel modelo = new DefaultTableModel() {
	    @Override
	    public boolean isCellEditable(int row, int column) {
	        return column == 2;
	    }
	};
	private String [] datos = new String [3];
	private JTextField tfBusqueda;
	private JButton btnBuscar;
	private JComboBox cbMaterias;

	
	public VentanaProfesor() {
		setTitle("VENTANA PROFESOR");
		setIconImage(Toolkit.getDefaultToolkit().getImage(VentanaProfesor.class.getResource("/Imagenes/logo.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 509, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnVolver = new JButton("VOLVER");
		btnVolver.addActionListener(this);
		btnVolver.setBounds(388, 221, 95, 23);
		contentPane.add(btnVolver);
		
		table = new JTable();
		modelo.addColumn("NOMBRE");
		modelo.addColumn("CONTRASEÑA");
		modelo.addColumn("NOTAS");
		table.setModel(modelo);
		table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
		    @Override
		    public Component getTableCellRendererComponent(JTable table, Object value,
		                                                   boolean isSelected, boolean hasFocus,
		                                                   int row, int column) {

		        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

		        // Si está seleccionada → color azul por defecto
		        if (isSelected) {
		            c.setBackground(table.getSelectionBackground());
		        } 
		        // Filas pares
		        else if (row % 2 == 0) {
		            c.setBackground(new Color(230, 240, 255)); // azul claro
		        } 
		        // Filas impares
		        else {
		            c.setBackground(Color.WHITE);
		        }

		        return c;
		    }
		});
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 40, 473, 159);
		contentPane.add(scrollPane);
		
		scrollPane.setViewportView(table);
		
		btnGuardar = new JButton("GUARDAR");
		btnGuardar.addActionListener(this);
		btnGuardar.setBounds(277, 221, 101, 23);
		contentPane.add(btnGuardar);
		
		tfBusqueda = new JTextField();
		tfBusqueda.setText("Inserte texto para buscar");
		tfBusqueda.setForeground(Color.GRAY);
		tfBusqueda.addFocusListener(this);
		tfBusqueda.setForeground(new Color(128, 128, 128));
		tfBusqueda.setBounds(10, 11, 175, 20);
		contentPane.add(tfBusqueda);
		tfBusqueda.setColumns(10);
		
		btnBuscar = new JButton("");
		btnBuscar.addActionListener(this);
		btnBuscar.setIcon(new ImageIcon(VentanaProfesor.class.getResource("/Imagenes/lupa.png")));
		btnBuscar.setBounds(186, 0, 40, 40); // ajusta tamaño al icono

		btnBuscar.setBorderPainted(false); //Quita el borde
		btnBuscar.setContentAreaFilled(false); //Quita el fondo gris
		btnBuscar.setFocusPainted(false); //Evita que aparezca el rectángulo punteado cuando el botón tiene foco
		btnBuscar.setOpaque(false); //botón transparente
		
		contentPane.add(btnBuscar);

		//Foco para el textField
		/*SwingUtilities.invokeLater(() -> {
			tfBusqueda.requestFocus(); 
		});*/
		contentPane.setFocusable(true);
		
		cbMaterias = new JComboBox();
		cbMaterias.addActionListener(this);
		cbMaterias.setBounds(277, 10, 206, 22);
		cargarMaterias();
		contentPane.add(cbMaterias);
		

		
	}

	private void cargarMaterias() {
		GestionBD gbd = new GestionBD();

	    int idUsuario = Logeo.usuarioLogueadoId;

	    ArrayList<String> materias = gbd.obtenerMateriasPorProfesor(idUsuario);

	    cbMaterias.addItem("Selecciona una opción");

	    for (String m : materias) {
	        cbMaterias.addItem(m);
	    }
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		Object ob = e.getSource();
		if(ob.equals(cbMaterias)) {
			cargarTabla();
		}
		
		if(ob.equals(btnBuscar)) {

		    modelo.setRowCount(0); // limpiar tabla

		    String texto = tfBusqueda.getText().trim();

		    String materiaSeleccionada = (String) cbMaterias.getSelectedItem();

		    if (materiaSeleccionada == null || materiaSeleccionada.equals("Selecciona una opción")) {
		        return;
		    }

		    GestionBD gbd = new GestionBD();
		    int idMateria = gbd.obtenerIdMateria(materiaSeleccionada);

		    // cargar TODOS
		    if (texto.isEmpty() || texto.equals("Inserte texto para buscar")) {
		        ArrayList<String[]> alumnos = gbd.obtenerAlumnosPorMateria(idMateria);

		        for (String[] fila : alumnos) {
		            fila[1] = "********";
		            modelo.addRow(fila);
		        }
		    } 
		    // buscar por nombre
		    else {
		        ArrayList<String[]> alumnos = gbd.buscarAlumnosPorNombre(idMateria, texto);

		        for (String[] fila : alumnos) {
		            fila[1] = "********";
		            modelo.addRow(fila);
		        }
		    }
		}
		
		if(ob.equals(btnVolver)) {
			pv = new Logeo();
			pv.setVisible(true);
			dispose();
		}
		if(ob.equals(btnGuardar)) {
			if(ob.equals(btnGuardar)) {

			    GestionBD gbd = new GestionBD();

			    String materiaSeleccionada = (String) cbMaterias.getSelectedItem();

			    if (materiaSeleccionada == null || materiaSeleccionada.equals("Selecciona una opción")) {
			        return;
			    }

			    int idMateria = gbd.obtenerIdMateria(materiaSeleccionada);

			    for (int i = 0; i < modelo.getRowCount(); i++) {

			        String usuario = modelo.getValueAt(i, 0).toString();
			        Object notaObj = modelo.getValueAt(i, 2);

			        //Comprobamos que es distinto de null. Si es asi convierte String, sino guarda vacío.
			        String nota = (notaObj != null) ? notaObj.toString() : "";

			        gbd.actualizarNota(usuario, idMateria, nota);
			    }

			    JOptionPane.showMessageDialog(null, "Notas actualizadas correctamente");
			}
			
		}
		
	}
	
	
	@Override
	public void focusGained(FocusEvent e) {
		if (tfBusqueda.getText().equals("Inserte texto para buscar")) {
            tfBusqueda.setText("");
            tfBusqueda.setForeground(Color.BLACK); //color negro
        }
	}
	@Override
	public void focusLost(FocusEvent e) {
		if (tfBusqueda.getText().isEmpty()) {
            tfBusqueda.setText("Inserte texto para buscar");
            tfBusqueda.setForeground(Color.GRAY); // color gris
        }
	}
	
	private void cargarTabla() {

	    modelo.setRowCount(0); // limpiar tabla

	    String materiaSeleccionada = (String) cbMaterias.getSelectedItem();

	    if (materiaSeleccionada == null || materiaSeleccionada.equals("Selecciona una opción")) {
	        return;
	    }

	    GestionBD gbd = new GestionBD();

	    int idMateria = gbd.obtenerIdMateria(materiaSeleccionada);

	    ArrayList<String[]> alumnos = gbd.obtenerAlumnosPorMateria(idMateria);

	    for (String[] fila : alumnos) {
	        // ocultar contraseña
	        fila[1] = "********";

	        modelo.addRow(fila);
	    }
	}
	
}
