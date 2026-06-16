package cruz_del_sur.servicios;

import cruz_del_sur.datos.Almacen;
import cruz_del_sur.enums.RolEnum;
import cruz_del_sur.modelos.Usuario;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;

/**
 * Servicio de autenticación: login y registro de usuarios.
 */
public class AuthService {

    private static Usuario sesionActual = null;

    public static Usuario getSesionActual() { return sesionActual; }
    public static boolean haySesion()       { return sesionActual != null; }

    public static void cerrarSesion() {
        sesionActual = null;
        System.out.println(Colores.BRIGHT_VERDE + "✔ Sesión cerrada." + Colores.RESET);
    }

    // ─── Login ─────────────────────────────────────────────────────────────
    public static boolean login() {
        ConsolaUtils.titulo("INICIAR SESIÓN");

        int intentos = 3;
        while (intentos > 0) {
            String email = ConsolaUtils.leerTexto(Colores.BRIGHT_CYAN + "📧 Email: " + Colores.RESET);
            System.out.print(Colores.BRIGHT_AMARILLO + "🔐 Contraseña: " + Colores.RESET);
            String pass  = ConsolaUtils.getSc().nextLine().trim();

            Usuario u = Almacen.buscarUsuarioPorEmail(email);

            if (u == null || !u.getPassword().equals(pass)) {
                intentos--;
                ConsolaUtils.error("Email o contraseña incorrectos. Intentos restantes: " + intentos);
                continue;
            }
            if (u.isBloqueado()) {
                ConsolaUtils.error("Tu cuenta está bloqueada. Contacta al administrador.");
                return false;
            }
            sesionActual = u;
            System.out.println();
            System.out.println(Colores.BG_VERDE + Colores.BLANCO + Colores.NEGRITA +
                    " ✔ Bienvenido, " + u.getNombre() + " " + Colores.RESET);
            return true;
        }
        ConsolaUtils.error("Demasiados intentos fallidos.");
        return false;
    }

    // ─── Registro ──────────────────────────────────────────────────────────
    public static boolean registrar() {
        ConsolaUtils.titulo("REGISTRARSE");

        while (true) {
            try {
                String nombre = ConsolaUtils.leerTexto(Colores.BRIGHT_VERDE + "👤 Nombre completo: " + Colores.RESET);
                String email  = ConsolaUtils.leerTexto(Colores.BRIGHT_CYAN  + "📧 Email: "          + Colores.RESET);

                if (Almacen.buscarUsuarioPorEmail(email) != null) {
                    ConsolaUtils.error("Ese email ya está registrado.");
                    continue;
                }

                System.out.print(Colores.BRIGHT_AMARILLO + "🔐 Contraseña (mín. 4 caracteres): " + Colores.RESET);
                String pass = ConsolaUtils.getSc().nextLine().trim();

                String id = Almacen.generarIdUsuario();
                Usuario nuevo = new Usuario(id, nombre, email, pass, RolEnum.CLIENTE);
                Almacen.usuarios.add(nuevo);

                ConsolaUtils.exito("Cuenta creada exitosamente. ¡Ya puedes iniciar sesión!");
                return true;

            } catch (IllegalArgumentException e) {
                ConsolaUtils.error(e.getMessage());
            }
        }
    }
}
