package vista;

import java.awt.EventQueue;
import javax.swing.JOptionPane;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;

public class FrmRegistro extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Nombre;
	private JTextField Apellido;
	private JButton btnSiguiente;
	private JLabel lblEmail;
	private JTextField email;
	private JLabel lblTelefono;
	private JTextField Teléfono;
	private boolean desdePrincipal;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmRegistro frame = new FrmRegistro();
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
	public FrmRegistro() {
		setTitle("Registro");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 349, 419);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnSiguiente = new JButton("Siguiente");
		btnSiguiente.addActionListener(this);
		btnSiguiente.setBackground(new Color(114, 182, 233));
		btnSiguiente.setBounds(104, 334, 119, 23);
		contentPane.add(btnSiguiente);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(34, 62, 48, 14);
		contentPane.add(lblNombre);
		
		Nombre = new JTextField();
		Nombre.setBounds(44, 87, 237, 20);
		contentPane.add(Nombre);
		Nombre.setColumns(10);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setBounds(34, 125, 48, 14);
		contentPane.add(lblApellido);
		
		Apellido = new JTextField();
		Apellido.setColumns(10);
		Apellido.setBounds(44, 150, 237, 20);
		contentPane.add(Apellido);
		
		lblEmail = new JLabel("Email");
		lblEmail.setBounds(34, 195, 48, 14);
		contentPane.add(lblEmail);
		
		email = new JTextField();
		email.setColumns(10);
		email.setBounds(44, 220, 237, 20);
		contentPane.add(email);
		
		lblTelefono = new JLabel("Número de teléfono ");
		lblTelefono.setBounds(34, 258, 247, 14);
		contentPane.add(lblTelefono);
		
		Teléfono = new JTextField();
		Teléfono.setColumns(10);
		Teléfono.setBounds(44, 283, 237, 20);
		contentPane.add(Teléfono);

	}
	
	public FrmRegistro(boolean desdePrincipal) {

	    this();

	    this.desdePrincipal = desdePrincipal;

	}
	
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnSiguiente) {
			handle_btnEntrar_actionPerformed(e);
		}
	}
	protected void handle_btnEntrar_actionPerformed(ActionEvent e) {
		

	    String nombre = Nombre.getText();
	    String apellido = Apellido.getText();
	    String correo = email.getText();
	    String telefono = Teléfono.getText();
	    
	    if (Nombre.getText().trim().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Debe ingresar el nombre.");
	        return;
	    }

	    if (Apellido.getText().trim().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Debe ingresar el apellido.");
	        return;
	    }

	    if (email.getText().trim().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Debe ingresar el correo.");
	        return;
	    }

	    if (Teléfono.getText().trim().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Debe ingresar el teléfono.");
	        return;
	    }

	    FrmRegistro2 ventana = new FrmRegistro2(nombre, apellido, correo, telefono, desdePrincipal);
	    ventana.setVisible(true);	}
}
