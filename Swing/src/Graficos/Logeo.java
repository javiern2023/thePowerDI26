package Graficos;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import BaseDatos.GestionBD;
import javax.swing.JComboBox;
import javax.swing.JSeparator;
import java.awt.Toolkit;

public class Logeo extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	public static int usuarioLogueadoId;
	private JPanel contentPane;
	private JTextField tfNombre;
	private JPasswordField pfContrasenia;
	private JButton btnEntrar;
	private JButton btnSalir;
	private JButton btnLimpiar;
	private VentanaProfesor vp;
	private VentanaAlumno va;
	private GestionBD gbd;
	private JComboBox comboBox;
	private JButton btnRegistro;
	private Registro rg;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Logeo frame = new Logeo();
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
	public Logeo() {
		setResizable(false);
		setTitle("VENTANA LOGEO");
		setIconImage(Toolkit.getDefaultToolkit().getImage(Logeo.class.getResource("/Imagenes/logo.png")));
		gbd = new GestionBD();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 285);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNombre = new JLabel("NOMBRE");
		lblNombre.setBounds(10, 37, 93, 14);
		contentPane.add(lblNombre);
		
		tfNombre = new JTextField();
		tfNombre.setBounds(97, 34, 169, 20);
		contentPane.add(tfNombre);
		tfNombre.setColumns(10);
		
		JLabel lblPass = new JLabel("CONTRASEÑA");
		lblPass.setBounds(10, 90, 93, 14);
		contentPane.add(lblPass);
		
		pfContrasenia = new JPasswordField();
		pfContrasenia.setBounds(97, 87, 169, 20);
		contentPane.add(pfContrasenia);
		
		btnSalir = new JButton("SALIR");
		btnSalir.addActionListener(this);
		btnSalir.setBounds(335, 212, 89, 23);
		contentPane.add(btnSalir);
		
		btnEntrar = new JButton("ENTRAR");
		btnEntrar.addActionListener(this);
		btnEntrar.setBounds(230, 212, 89, 23);
		contentPane.add(btnEntrar);
		
		btnLimpiar = new JButton("LIMPIAR");
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(123, 212, 89, 23);
		contentPane.add(btnLimpiar);
		
		JLabel lbCargo = new JLabel("CARGO");
		lbCargo.setBounds(10, 143, 93, 14);
		contentPane.add(lbCargo);
		
		comboBox = new JComboBox();
		comboBox.setBounds(97, 139, 169, 22);
		comboBox.addItem("Selecciona una opción");
		cargarComboBox();
		contentPane.add(comboBox);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 199, 414, 2);
		contentPane.add(separator);
		
		JLabel imagen = new JLabel("");
		imagen.setIcon(new ImageIcon(Logeo.class.getResource("/Imagenes/logo.png")));
		imagen.setBounds(291, 40, 109, 132);
		contentPane.add(imagen);
		
		btnRegistro = new JButton("REGISTRO");
		btnRegistro.addActionListener(this);
		btnRegistro.setBounds(14, 212, 99, 23);
		contentPane.add(btnRegistro);
				
	}

	
	protected void cargarComboBox() {
		GestionBD gestionBD = new GestionBD();
	    ArrayList<String> cargos = gestionBD.cargarRoles();

	    for (String cargo : cargos) {
	        comboBox.addItem(cargo);
	    }
	}
	@SuppressWarnings("deprecation")
	@Override
	public void actionPerformed(ActionEvent e) {
		Object ob = e.getSource();
		if (ob.equals(btnSalir)) {
			System.exit(EXIT_ON_CLOSE);
		}
		if(ob.equals(btnEntrar)) {
			
			if(tfNombre.getText().equals("") || pfContrasenia.getText().equals("") || comboBox.getSelectedIndex()==0) {
		        JOptionPane.showMessageDialog(null, "Algún valor vacío o seleccione cargo");
		    } else {

		        int idUsuario = gbd.buscarUsuarioId(
		                tfNombre.getText(),
		                pfContrasenia.getText(),
		                comboBox.getSelectedItem().toString()
		        );

		        if(idUsuario != -1) {

		            Logeo.usuarioLogueadoId = idUsuario;

		            String cargo = gbd.obtenerCargoUsuario(tfNombre.getText(), pfContrasenia.getText());

		            if (cargo == null) {
		                JOptionPane.showMessageDialog(null, "No se ha podido obtener el cargo");
		                return;
		            }
		            if(cargo.equalsIgnoreCase("profesor")) {
		                vp = new VentanaProfesor();
		                vp.setVisible(true);
		            }
		            else if(cargo.equalsIgnoreCase("alumno")) {
		                va = new VentanaAlumno();
		                va.setVisible(true);
		            }

		            dispose();

		        } else {
		            JOptionPane.showMessageDialog(null, "Usuario no existe");
		        }
		    }
		}
		if (ob.equals(btnLimpiar)) {
			tfNombre.setText("");;
			pfContrasenia.setText("");;
		}
		if(ob.equals(btnRegistro)) {
			rg = new Registro();
			rg.setVisible(true);
			this.dispose();
		}
	}
	
}
