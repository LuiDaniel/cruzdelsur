package cruz_del_sur.modelos;
import cruz_del_sur.enums.RolEnum;
import java.util.regex.Pattern;

public class Usuario {

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    private String id;
    private String nombre;
    private String email;
    private String password;
    private RolEnum rol;
    private boolean bloqueado;

    public Usuario(String id, String nombre, String email, String password, RolEnum rol) {
        setId(id);
        setNombre(nombre);
        setEmail(email);
        setPassword(password);
        this.rol = rol;
        this.bloqueado = false;
    }

    // Getters
    public String getId()         { return id; }
    public String getNombre()     { return nombre; }
    public String getEmail()      { return email; }
    public String getPassword()   { return password; }
    public RolEnum getRol()       { return rol; }
    public boolean isBloqueado()  { return bloqueado; }

    // Setters con validación
    public void setId(String id) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID no puede estar vacío.");
        this.id = id.trim();
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 2)
            throw new IllegalArgumentException("El nombre debe tener al menos 2 caracteres.");
        this.nombre = nombre.trim();
    }

    public void setEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email.trim()).matches())
            throw new IllegalArgumentException("El correo electrónico no tiene un formato válido.");
        this.email = email.trim().toLowerCase();
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 4)
            throw new IllegalArgumentException("La contraseña debe tener al menos 4 caracteres.");
        this.password = password;
    }

    public void setRol(RolEnum rol) {
        if (rol == null)
            throw new IllegalArgumentException("El rol no puede ser nulo.");
        this.rol = rol;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    @Override
    public String toString() {
        return String.format("Usuario[id=%s, nombre=%s, email=%s, rol=%s, bloqueado=%s]",
                id, nombre, email, rol, bloqueado);
    }
}
