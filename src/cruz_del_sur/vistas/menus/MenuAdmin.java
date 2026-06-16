package cruz_del_sur.vistas.menus;

import cruz_del_sur.modelos.Usuario;
import cruz_del_sur.servicios.AdminService;
import cruz_del_sur.servicios.AuthService;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;


//Menú del administrador: gestión CRUD completa + reportes.
public class MenuAdmin {

    public static void mostrar() {
        Usuario admin  = AuthService.getSesionActual();
        boolean correr = true;

        while (correr) {
            System.out.println();
            System.out.println(Colores.BG_ROJO + Colores.BLANCO + Colores.NEGRITA +
                    "  ── PANEL ADMINISTRADOR ── " + admin.getNombre() + "  " + Colores.RESET);
            System.out.println();
            System.out.println(Colores.BRIGHT_CYAN    + "  1. " + Colores.RESET + "Gestión de rutas");
            System.out.println(Colores.BRIGHT_VERDE   + "  2. " + Colores.RESET + "Gestión de viajes");
            System.out.println(Colores.BRIGHT_AMARILLO+ "  3. " + Colores.RESET + "Gestión de buses");
            System.out.println(Colores.BRIGHT_MORADO  + "  4. " + Colores.RESET + "Gestión de usuarios");
            System.out.println(Colores.CYAN           + "  5. " + Colores.RESET + "Ver todas las reservas");
            System.out.println(Colores.CYAN           + "  6. " + Colores.RESET + "Cancelar reserva");
            System.out.println(Colores.CYAN           + "  7. " + Colores.RESET + "Buscar reserva");
            System.out.println(Colores.BRIGHT_AZUL    + "  8. " + Colores.RESET + "Reportes y estadísticas");
            System.out.println(Colores.BRIGHT_NEGRO   + "  0. " + Colores.RESET + "Cerrar sesión");
            System.out.println();
            System.out.print(Colores.NEGRITA + "Seleccione una opción: " + Colores.RESET);
            int op = ConsolaUtils.leerOpcion(0, 8);

            switch (op) {
                case 1: AdminService.gestionRutas();        break;
                case 2: AdminService.gestionViajes();       break;
                case 3: AdminService.gestionBuses();        break;
                case 4: AdminService.gestionUsuarios();     break;
                case 5: AdminService.verTodasReservas();    break;
                case 6: AdminService.cancelarReservaAdmin();break;
                case 7: AdminService.buscarReservaAdmin();  break;
                case 8: AdminService.reportes();            break;
                case 0:
                    AuthService.cerrarSesion();
                    correr = false;
                    break;
            }

            if (correr) ConsolaUtils.pausar();
        }
    }
}
