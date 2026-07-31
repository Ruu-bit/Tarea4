package vista;

import java.awt.EventQueue;
import controlador.UsuarioDAO;
import modelo.Usuario;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;



public class FrmPrincipal extends JFrame implements ActionListener {
	

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaUsuarios;
   

    private JButton btnNuevo;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnCerrarSesion;

    
    UsuarioDAO dao = new UsuarioDAO();
    DefaultTableModel modelo;
    
    /**
     * Launch the application.
     */
    
    
    
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FrmPrincipal frame = new FrmPrincipal();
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
    public FrmPrincipal() {

        setTitle("Clientes Registrados");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 688, 450);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5,5,5,5));
        setContentPane(contentPane);
        contentPane.setLayout(null);      

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 45, 620, 220);
        contentPane.add(scrollPane);
        
        JLabel lblAyuda = new JLabel("Doble clic en un campo para editar y presione Actualizar para guardar cambios");
        lblAyuda.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblAyuda.setBounds(30, 259, 500, 20);
        contentPane.add(lblAyuda);


        tablaUsuarios = new JTable();

        modelo = new DefaultTableModel();
        
        
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Correo");
        modelo.addColumn("Usuario");


        tablaUsuarios.setModel(modelo);

        scrollPane.setViewportView(tablaUsuarios);



        btnNuevo = new JButton("Nuevo");
        btnNuevo.setBounds(91, 290, 120, 30);
        btnNuevo.addActionListener(this);
        contentPane.add(btnNuevo);



        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(290, 290, 120, 30);
        btnActualizar.addActionListener(this);
        contentPane.add(btnActualizar);



        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(476, 290, 120, 30);
        btnEliminar.addActionListener(this);
        contentPane.add(btnEliminar);



        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBounds(277, 345, 150, 30);
        btnCerrarSesion.addActionListener(this);
        contentPane.add(btnCerrarSesion);

        cargarUsuarios();
        }
    
    public void cargarUsuarios(){

        modelo.setRowCount(0);

        ArrayList<Usuario> lista = dao.listarUsuarios();

        for(Usuario u : lista){

        	modelo.addRow(new Object[]{
        		    u.getId(),
        		    u.getNombre(),
        		    u.getApellido(),
        		    u.getTelefono(),
        		    u.getCorreo(),
        		    u.getUsuario()
        		});

        }

    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == btnCerrarSesion) {

            FrmLogin login = new FrmLogin();
            login.setVisible(true);

            this.dispose();
        }

        if(e.getSource() == btnNuevo) {

        	if(e.getSource() == btnNuevo) {

        		FrmRegistro registro = new FrmRegistro(true);
        		registro.setVisible(true);
        		this.dispose();

        }
        	
        }
        
        if(e.getSource() == btnActualizar) {

            if (tablaUsuarios.isEditing()) {
                tablaUsuarios.getCellEditor().stopCellEditing();
            }

            int fila = tablaUsuarios.getSelectedRow();

        	    if(fila == -1){

        	        JOptionPane.showMessageDialog(null,
        	                "Seleccione un usuario");

        	    } else {

        	        int id = Integer.parseInt(
        	                tablaUsuarios.getValueAt(fila, 0).toString()
        	        );

        	        String nombre = tablaUsuarios.getValueAt(fila, 1).toString();
        	        String apellido = tablaUsuarios.getValueAt(fila, 2).toString();
        	        String telefono = tablaUsuarios.getValueAt(fila, 3).toString();
        	        String correo = tablaUsuarios.getValueAt(fila, 4).toString();
        	        String usuario = tablaUsuarios.getValueAt(fila, 5).toString();


        	        Usuario u = new Usuario(
        	                usuario,
        	                nombre,
        	                apellido,
        	                telefono,
        	                correo,
        	                ""
        	        );

        	        u.setId(id);


        	        int respuesta = JOptionPane.showConfirmDialog(null,
        	                "¿Desea guardar los cambios?",
        	                "Confirmar actualización",
        	                JOptionPane.YES_NO_OPTION);


        	        if(respuesta == JOptionPane.YES_OPTION){

        	            if(dao.actualizar(u)){

        	                JOptionPane.showMessageDialog(null,
        	                        "Usuario actualizado");

        	                cargarUsuarios();

        	            }else{

        	                JOptionPane.showMessageDialog(null,
        	                        "Error al actualizar");

        	            }

        	        }

        	    }

        	}


      

        if(e.getSource() == btnEliminar) {

            int fila = tablaUsuarios.getSelectedRow();

            if(fila == -1){

                JOptionPane.showMessageDialog(null,
                        "Seleccione un usuario");

            } else {

                int id = Integer.parseInt(
                        tablaUsuarios.getValueAt(fila, 0).toString()
                );


                int respuesta = JOptionPane.showConfirmDialog(
                        null,
                        "¿Está seguro de eliminar este usuario?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION
                );


                if(respuesta == JOptionPane.YES_OPTION) {

                    if(dao.eliminar(id)) {

                        cargarUsuarios();

                        JOptionPane.showMessageDialog(null,
                                "Usuario eliminado");

                    } else {

                        JOptionPane.showMessageDialog(null,
                                "Error al eliminar");

                    }

                }

            }

        }
    }
}
