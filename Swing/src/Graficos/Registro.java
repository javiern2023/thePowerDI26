package Graficos;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import BaseDatos.GestionBD;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class Registro extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfNombre;
	private JPasswordField pfPass;
	private JTextField tfApellidos;
	private JPasswordField pfPass2;
	private JButton btnSalir;
	private JComboBox cbCargo;
	private JButton btnGuardar;
	private Logeo lg;

	public Registro() {
		setTitle("VENTANA REGISTRO");
		setIconImage(Toolkit.getDefaultToolkit().getImage(Registro.class.getResource("/Imagenes/logo.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNombre = new JLabel("NOMBRE");
		lblNombre.setBounds(21, 34, 93, 14);
		contentPane.add(lblNombre);
		
		tfNombre = new JTextField();
		tfNombre.setColumns(10);
		tfNombre.setBounds(21, 59, 134, 20);
		contentPane.add(tfNombre);
		
		JLabel lblPass = new JLabel("CONTRASEÑA");
		lblPass.setBounds(21, 101, 93, 14);
		contentPane.add(lblPass);
		
		pfPass = new JPasswordField();
		pfPass.setBounds(21, 126, 134, 20);
		contentPane.add(pfPass);
		
		JLabel lbCargo = new JLabel("CARGO");
		lbCargo.setBounds(21, 170, 93, 14);
		contentPane.add(lbCargo);
		
		cbCargo = new JComboBox();
		cbCargo.setBounds(21, 195, 168, 22);
		cbCargo.addItem("Selecciona una opción");
		cargarComboBox();
		contentPane.add(cbCargo);
		
		JLabel lblApellidos = new JLabel("APELLIDOS");
		lblApellidos.setBounds(209, 34, 93, 14);
		contentPane.add(lblApellidos);
		
		tfApellidos = new JTextField();
		tfApellidos.setColumns(10);
		tfApellidos.setBounds(209, 59, 168, 20);
		contentPane.add(tfApellidos);
		
		JLabel RlblPass2 = new JLabel("REPITE CONTRASEÑA");
		RlblPass2.setBounds(211, 101, 166, 14);
		contentPane.add(RlblPass2);
		
		pfPass2 = new JPasswordField();
		pfPass2.setBounds(211, 126, 166, 20);
		contentPane.add(pfPass2);
		
		btnSalir = new JButton("SALIR");
		btnSalir.addActionListener(this);
		btnSalir.setBounds(335, 227, 89, 23);
		contentPane.add(btnSalir);
		
		btnGuardar = new JButton("GUARDAR");
		btnGuardar.addActionListener(this);
		btnGuardar.setBounds(224, 227, 101, 23);
		contentPane.add(btnGuardar);

	}

	protected void cargarComboBox() {
		GestionBD gestionBD = new GestionBD();
	    ArrayList<String> cargos = gestionBD.cargarRoles();

	    for (String cargo : cargos) {
	    	cbCargo.addItem(cargo);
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
		if (ob.equals(btnGuardar)) {
			 String usuario = tfNombre.getText();
			 String pass = new String(pfPass.getPassword());
			 String pass2 = new String(pfPass2.getPassword());
			 String cargo = cbCargo.getSelectedItem().toString();
			
			 GestionBD gestionBD = new GestionBD();
			 
			 // 1. Validar campos vacíos
			 if (usuario.isEmpty() || pass.isEmpty() || pass2.isEmpty()) {
				 JOptionPane.showMessageDialog(this, "Rellena todos los campos");
			     return;
			 }
			 // 2. Validar contraseñas
			 if (!pass.equals(pass2)) {
				 JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden");
			     return;
			 }
			 // 3. Validar combo
			 if (cargo.equals("Selecciona una opción")) {
				 JOptionPane.showMessageDialog(this, "Selecciona un cargo");
			     return;
			 }
		    // 4. Comprobar si existe
			if (gestionBD.buscarUsuario(usuario,pass,cargo)) {
				JOptionPane.showMessageDialog(this, "El usuario ya existe");
			} 
			else {
				boolean insertado = gestionBD.insertarUsuario(usuario, pass, cargo);
				if (insertado) {
					JOptionPane.showMessageDialog(this, "Usuario guardado correctamente");
					limpiarCampos();
			    } else {
			    	JOptionPane.showMessageDialog(this, "Error al guardar usuario");
			    }
			}		
		}
	}
	
	private void limpiarCampos() {
	    tfNombre.setText("");
	    tfApellidos.setText(""); 
	    pfPass.setText("");
	    pfPass2.setText("");

	    cbCargo.setSelectedIndex(0); //Primer elemento
	}
	
}
