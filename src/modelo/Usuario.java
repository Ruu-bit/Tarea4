package modelo;


public class Usuario extends Persona{

    private int id;
    private String usuario;
    private String telefono;
    private String correo;
    private String password;
    
    public Usuario() {

        super();

    }


    public Usuario(String usuario, String nombre, String apellido,
            String telefono, String correo, String password) {

 super(nombre, apellido);

 this.usuario = usuario;
 this.telefono = telefono;
 this.correo = correo;
 this.password = password;

}

    public String getUsuario() {
        return usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPassword() {
        return password;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}