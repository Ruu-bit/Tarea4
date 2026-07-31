

package vista;


import controlador.UsuarioDAO;
import modelo.Usuario;
import javax.swing.JOptionPane;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FrmRegistro2 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPasswordField passwordField;
	private JTextField textField_1;
	private JPasswordField passwordField_1;
	private JButton btnFinalizarRegistro;
	
	UsuarioDAO dao = new UsuarioDAO();	
	
	private String nombre;
	private String apellido;
	private String correo;
	private String telefono;
	private boolean desdePrincipal;
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmRegistro2 frame = new FrmRegistro2();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmRegistro2(String nombre, String apellido, String correo, String telefono) {

	    this();

	    this.nombre = nombre;
	    this.apellido = apellido;
	    this.correo = correo;
	    this.telefono = telefono;

	}
	
	public FrmRegistro2(String nombre, String apellido, String correo, String telefono, boolean desdePrincipal) {

	    this(nombre, apellido, correo, telefono);

	    this.desdePrincipal = desdePrincipal;
	}
	
	
	/**
	 * Create the frame.
	 */
	public FrmRegistro2() {
		setTitle("Registro");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 349, 344);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblContrasea = new JLabel("Contraseña ");
		lblContrasea.setBounds(34, 117, 186, 14);
		contentPane.add(lblContrasea);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(44, 142, 237, 20);
		contentPane.add(passwordField);
		
		JLabel lblNombreDeUsuario = new JLabel("Nombre de Usuario");
		lblNombreDeUsuario.setBounds(34, 51, 201, 14);
		contentPane.add(lblNombreDeUsuario);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(44, 76, 237, 20);
		contentPane.add(textField_1);
		
		JLabel lblPassword_1 = new JLabel("Confirmar contraseña ");
		lblPassword_1.setBounds(34, 185, 152, 14);
		contentPane.add(lblPassword_1);
		
		passwordField_1 = new JPasswordField();
		passwordField_1.setBounds(44, 214, 237, 20);
		contentPane.add(passwordField_1);
		
		btnFinalizarRegistro = new JButton("Finalizar registro");
		btnFinalizarRegistro.addActionListener(this);
		btnFinalizarRegistro.setBackground(new Color(114, 182, 233));
		btnFinalizarRegistro.setBounds(101, 260, 145, 23);
		contentPane.add(btnFinalizarRegistro);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnFinalizarRegistro) {
			handle_btnFinalizarRegistro_actionPerformed(e);
		}
	}
	protected void handle_btnFinalizarRegistro_actionPerformed(ActionEvent e) {
		String usuario = textField_1.getText();

		String pass = String.valueOf(passwordField.getPassword());
		String confirmar = String.valueOf(passwordField_1.getPassword());


		if(usuario.isEmpty()) {

		    JOptionPane.showMessageDialog(null, "Ingrese nombre de usuario");

		}
		else if(pass.isEmpty() || confirmar.isEmpty()) {

		    JOptionPane.showMessageDialog(null, "Debe llenar las contraseñas");

		}
		else if(!pass.equals(confirmar)) {

		    JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");

		}
		else {

		    Usuario nuevo = new Usuario(
		            usuario,
		            nombre,
		            apellido,
		            telefono,
		            correo,
		            pass
		    );


		    if(dao.registrar(nuevo)) {

		        JOptionPane.showMessageDialog(null, "Usuario registrado correctamente");

		        if(desdePrincipal) {

		            FrmPrincipal principal = new FrmPrincipal();
		            principal.setVisible(true);

		        } else {

		            FrmLogin login = new FrmLogin();
		            login.setVisible(true);

		        }

		        this.dispose();
		    } else {

		        JOptionPane.showMessageDialog(null, "Error al registrar");

		    }
		}
	}
}