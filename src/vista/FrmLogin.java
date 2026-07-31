package vista;

import java.awt.EventQueue;
import controlador.UsuarioDAO;
import modelo.Usuario;
import javax.swing.JOptionPane;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class FrmLogin extends JFrame implements ActionListener {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JPasswordField passwordField;
	private JButton btnIniciarsesion;
	private JButton btnRegistrarme;
	
	UsuarioDAO dao = new UsuarioDAO();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmLogin frame = new FrmLogin();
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
	public FrmLogin() {
		setTitle("Bienvenido");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		btnIniciarsesion = new JButton("Iniciar Sesion");
		btnIniciarsesion.addActionListener(this);
		btnIniciarsesion.setBackground(new Color(114, 182, 233));
		btnIniciarsesion.setBounds(163, 184, 115, 22);
		contentPane.add(btnIniciarsesion);
		
		btnRegistrarme = new JButton("Registrarme");
		btnRegistrarme.addActionListener(this);
		btnRegistrarme.setBackground(new Color(114, 182, 233));
		btnRegistrarme.setBounds(163, 212, 115, 22);
		contentPane.add(btnRegistrarme);
		
		textField = new JTextField();
		textField.setBounds(110, 83, 231, 20);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblUsuario = new JLabel("Ingrese su nombre de usuario:");
		lblUsuario.setBounds(110, 60, 231, 14);
		contentPane.add(lblUsuario);
		
		JLabel lblPassword = new JLabel("Introduzca su clave de acceso:");
		lblPassword.setBounds(110, 114, 231, 14);
		contentPane.add(lblPassword);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(110, 139, 231, 20);
		contentPane.add(passwordField);

	}
	public void actionPerformed(ActionEvent e) {

	    if(e.getSource() == btnIniciarsesion) {

	        String usuario = textField.getText();
	        String password = String.valueOf(passwordField.getPassword());


	        if(usuario.isEmpty() || password.isEmpty()) {

	            JOptionPane.showMessageDialog(null,
	                    "Debe ingresar su usuario y contraseña, si no está registrado debe registrarse");

	        } else {

	            Usuario u = dao.iniciarSesion(usuario, password);


	            if(u != null) {

	                JOptionPane.showMessageDialog(null,
	                        "Bienvenido " + u.getNombre());

	                FrmPrincipal principal = new FrmPrincipal();
	                principal.setVisible(true);

	                this.dispose();

	            } else {

	                JOptionPane.showMessageDialog(null,
	                        "Usuario o contraseña incorrectos");

	            }

	        }
	    }


	    if(e.getSource() == btnRegistrarme) {

	        FrmRegistro registro = new FrmRegistro();
	        registro.setVisible(true);
	        this.dispose();

	    }

	}
}
