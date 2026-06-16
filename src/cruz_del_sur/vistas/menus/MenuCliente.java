package cruz_del_sur.vistas.menus;

import cruz_del_sur.modelos.Usuario;
import cruz_del_sur.servicios.AuthService;
import cruz_del_sur.servicios.ReservaService;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;
import cruz_del_sur.vistas.detalles.Contactos;
import cruz_del_sur.vistas.detalles.TerminosCondiciones;

/**
 * Menú del cliente autenticado.
 */
public class MenuCliente {

    public static void mostrar() {
        Usuario usuario = AuthService.getSesionActual();
        boolean correr  = true;

        while (correr) {
            System.out.println();
            System.out.println(Colores.BG_MORADO + Colores.BLANCO + Colores.NEGRITA +
                    "  ── PANEL DEL CLIENTE ─── Hola, " + usuario.getNombre() + "  " + Colores.RESET);
            System.out.println();
            System.out.println(Colores.BRIGHT_CYAN    + "  1. " + Colores.RESET + "Comprar pasaje");
            System.out.println(Colores.BRIGHT_VERDE   + "  2. " + Colores.RESET + "Ver mis reservas");
            System.out.println(Colores.BRIGHT_AMARILLO+ "  3. " + Colores.RESET + "Ver mis boletas");
            System.out.println(Colores.BRIGHT_ROJO    + "  4. " + Colores.RESET + "Cancelar una reserva");
            System.out.println(Colores.CYAN           + "  5. " + Colores.RESET + "Contactos");
            System.out.println(Colores.CYAN           + "  6. " + Colores.RESET + "Términos y condiciones");
            System.out.println(Colores.BRIGHT_NEGRO   + "  0. " + Colores.RESET + "Cerrar sesión");
            System.out.println();
            System.out.print(Colores.NEGRITA + "Seleccione una opción: " + Colores.RESET);
            int op = ConsolaUtils.leerOpcion(0, 6);

            switch (op) {
                case 1: ReservaService.comprarPasaje(usuario);         break;
                case 2: ReservaService.verMisReservas(usuario);        break;
                case 3: ReservaService.verMisBoletas(usuario);         break;
                case 4: ReservaService.cancelarMiReserva(usuario);     break;
                case 5: Contactos.mostrar();                           break;
                case 6: TerminosCondiciones.mostrar();                 break;
                case 0:
                    AuthService.cerrarSesion();
                    correr = false;
                    break;
            }

            if (correr) ConsolaUtils.pausar();
        }
    }
}
