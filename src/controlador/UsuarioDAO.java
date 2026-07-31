package controlador;

import java.util.ArrayList;


import javax.swing.JOptionPane;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import conexion.Conexion;
import modelo.Usuario;

public class UsuarioDAO {

    public boolean registrar(Usuario usuario) {

        String sql = "INSERT INTO usuarios(usuario,nombre,apellido,telefono,correo,password) VALUES (?,?,?,?,?,?)";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getUsuario());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getApellido());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getCorreo());
            ps.setString(6, usuario.getPassword());

            ps.executeUpdate();

            con.close();

            return true;

        } catch(Exception e){

            if(e.getMessage().contains("Duplicate")){

                JOptionPane.showMessageDialog(null,
                        "El nombre de usuario ya está registrado");

            }else{

                e.printStackTrace();

                JOptionPane.showMessageDialog(null,
                        "Error al registrar usuario");

            }

            return false;

        }
        }

    
    
    public Usuario iniciarSesion(String usuario, String password) {

        Usuario u = null;

        String sql = "SELECT * FROM usuarios WHERE usuario=? AND password=?";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                u = new Usuario();

                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setTelefono(rs.getString("telefono"));
                u.setCorreo(rs.getString("correo"));
                u.setPassword(rs.getString("password"));

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return u;
    }
    
    public ArrayList<Usuario> listarUsuarios(){

        ArrayList<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();


            while(rs.next()){

                Usuario u = new Usuario();

                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setApellido(rs.getString("apellido"));
                u.setTelefono(rs.getString("telefono"));
                u.setCorreo(rs.getString("correo"));
                u.setPassword(rs.getString("password"));


                lista.add(u);
            }


            con.close();

        } catch(Exception e){

            e.printStackTrace();

        }


        return lista;
    }
    
    public boolean eliminar(int id){

        String sql = "DELETE FROM usuarios WHERE id=?";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            con.close();

            return true;

        } catch(Exception e){

            e.printStackTrace();
            return false;

        }
        
        
    }
    
    public boolean actualizar(Usuario usuario){

        String sql = "UPDATE usuarios SET nombre=?, apellido=?, telefono=?, correo=?, usuario=? WHERE id=?";

        try {

            Connection con = Conexion.conectar();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getTelefono());
            ps.setString(4, usuario.getCorreo());
            ps.setString(5, usuario.getUsuario());
            ps.setInt(6, usuario.getId());

            int filas = ps.executeUpdate();

            System.out.println("Filas actualizadas: " + filas);

            con.close();

            return filas > 0;

        } catch(Exception e){

            e.printStackTrace();
            return false;

        }
    }

}