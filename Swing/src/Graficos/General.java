package Graficos;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import BaseDatos.ConexionBD;
import BaseDatos.GestionBD;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import javax.swing.JMenu;
import javax.swing.JTabbedPane;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import javax.swing.JCheckBox;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JToggleButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import com.toedter.calendar.JCalendar;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class General extends JFrame implements ActionListener, ChangeListener, MouseListener, PropertyChangeListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JCheckBox checkSMR;
	private JCheckBox checkDaw;
	private JCheckBox checkDam;
	private JPanel panel;
	private ButtonGroup ciclo = new ButtonGroup();
	private JTextField tfCiclo;
	private JSpinner spinner;
	private JTextField tfSlider;
	private JSlider slider;
	private JTextField tfCita;
	private JCalendar calendar;
	SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					General frame = new General();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public General() throws SQLException {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 464, 479);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		panel = new JPanel();
		panel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Ciclos Formativos", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));
		panel.setBounds(36, 39, 170, 114);
		contentPane.add(panel);
		panel.setLayout(null);
		
		checkDam = new JCheckBox("DAM");
		checkDam.addMouseListener(this);
		checkDam.setSelected(true);
		checkDam.setBounds(6, 22, 97, 23);
		panel.add(checkDam);
		
		checkSMR = new JCheckBox("SMR");
		checkSMR.addMouseListener(this);
		checkSMR.setBounds(6, 48, 97, 23);
		panel.add(checkSMR);
		
		checkDaw = new JCheckBox("DAW");
		checkDaw.addMouseListener(this);
		checkDaw.setBounds(6, 74, 97, 23);
		panel.add(checkDaw);
		
		ciclo.add(checkDam);
		ciclo.add(checkSMR);
		ciclo.add(checkDaw);
		
		spinner = new JSpinner();
		spinner.setModel(new SpinnerNumberModel(1, 1, 2, 1));
		spinner.setBounds(310, 50, 30, 20);
		contentPane.add(spinner);
		
		JLabel lblNewLabel = new JLabel("CURSO");
		lblNewLabel.setBounds(245, 52, 55, 17);
		contentPane.add(lblNewLabel);
		
		JToggleButton tglbtnNewToggleButton = new JToggleButton("BOTÓN PULSADO");
		tglbtnNewToggleButton.setBounds(294, 396, 144, 23);
		contentPane.add(tglbtnNewToggleButton);
		
		tfCiclo = new JTextField();
		tfCiclo.setBounds(310, 92, 86, 20);
		tfCiclo.setText("DAM");
		contentPane.add(tfCiclo);
		tfCiclo.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("CICLO");
		lblNewLabel_1.setBounds(245, 95, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		slider = new JSlider();
		slider.setMinimum(0);           // valor mínimo
		slider.setMaximum(10); 			// valor máximo
		slider.setValue(4);				// valor inicial
		slider.setMajorTickSpacing(2);  // separación de las líneas grandes (con números)
		slider.setMinorTickSpacing(1);  // separación de las líneas pequeñas
		slider.setPaintTicks(true);     // dibuja las líneas
		slider.setPaintLabels(true);    // dibuja los números
		slider.setBounds(36, 194, 264, 40);
		slider.addChangeListener(this);
		contentPane.add(slider);
		
		tfSlider = new JTextField();
		tfSlider.setBounds(333, 194, 86, 20);
		contentPane.add(tfSlider);
		tfSlider.setColumns(10);
		
		tfCita = new JTextField();
		tfCita.addActionListener(this);
		tfCita.setBounds(245, 319, 86, 20);
		contentPane.add(tfCita);
		tfCita.setColumns(10);
		
		calendar = new JCalendar();
		calendar.addPropertyChangeListener(this);
		calendar.setBounds(10, 266, 184, 153);
		contentPane.add(calendar);
		
		JLabel lblNewLabel_2 = new JLabel("CITA");
		lblNewLabel_2.setBounds(245, 294, 46, 14);
		contentPane.add(lblNewLabel_2);
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		Object ob = e.getSource();
		if(ob.equals(tfCita)) {
			try {
	            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
	            Date fecha = formato.parse(tfCita.getText());

	            calendar.setDate(fecha);

	        } catch (Exception ex) {
	            JOptionPane.showMessageDialog(null, "Formato incorrecto (dd-MM-yyyy)");
	        }
		}
	}	
	
	//Eventos del ratón
	public void addMouseListener(ActionEvent e) {
		
	}

	// Al pulsar y soltar
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	// Al pulsar pero sin soltar
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	// Al soltar después de pulsar
	@Override
	public void mouseReleased(MouseEvent e) {
		
		
	}

	// El ratón está encima
	@Override
	public void mouseEntered(MouseEvent e) {
		Object source = e.getSource();

	    if (source == checkDam) {
	        tfCiclo.setText("DAM");
	    } else if (source == checkSMR) {
	        tfCiclo.setText("SMR");
	    } else if (source == checkDaw) {
	        tfCiclo.setText("DAW");
	    }
		
	}

	// Cuando no está encima, es decir sale
	@Override
	public void mouseExited(MouseEvent e) {
		if (checkDam.isSelected()) {
	        tfCiclo.setText("DAM");
	    } else if (checkSMR.isSelected()) {
	        tfCiclo.setText("SMR");
	    } else if (checkDaw.isSelected()) {
	        tfCiclo.setText("DAW");
	    }
		
	}


	//Cambios en el estado de un elemento
	@Override
	public void stateChanged(ChangeEvent e) {
		if (!slider.getValueIsAdjusting()) {
            tfSlider.setText(String.valueOf(slider.getValue()));
        }
		
	}


	//Cambios de propiedad de un elemento
	@Override
	public void propertyChange(PropertyChangeEvent evt) {
		Date fechaSeleccionada = calendar.getDate();
        if (fechaSeleccionada != null) {
            tfCita.setText(formato.format(fechaSeleccionada));
        }
		
	}
	
}
