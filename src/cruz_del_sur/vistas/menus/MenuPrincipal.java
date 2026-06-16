package cruz_del_sur.vistas.menus;

import cruz_del_sur.enums.RolEnum;
import cruz_del_sur.modelos.Usuario;
import cruz_del_sur.servicios.AuthService;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;

/**
 * Menú de acceso principal: Iniciar sesión / Registrarse / Salir
 */
public class MenuPrincipal {

    public static void mostrar() {
        boolean correr = true;
        while (correr) {
            System.out.println();
            System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA +
                    "  ══════════════════════════════════════════  " + Colores.RESET);
            System.out.println(Colores.BG_AZUL + Colores.BRIGHT_AMARILLO + Colores.NEGRITA +
                    "           ✈  BIENVENIDO A CRUZ DEL SUR  ✈   " + Colores.RESET);
            System.out.println(Colores.BG_AZUL + Colores.BLANCO +
                    "        El Placer de Viajar en Bus           " + Colores.RESET);
            System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA +
                    "  ══════════════════════════════════════════  " + Colores.RESET);
            System.out.println();
            System.out.println(Colores.BRIGHT_CYAN   + "  1. " + Colores.RESET + "Iniciar sesión");
            System.out.println(Colores.BRIGHT_VERDE  + "  2. " + Colores.RESET + "Registrarse");
            System.out.println(Colores.BRIGHT_ROJO   + "  0. " + Colores.RESET + "Salir");
            System.out.println();
            System.out.print(Colores.NEGRITA + "Seleccione una opción: " + Colores.RESET);
            int op = ConsolaUtils.leerOpcion(0, 2);

            switch (op) {
                case 1:
                    boolean ok = AuthService.login();
                    if (ok) {
                        Usuario u = AuthService.getSesionActual();
                        if (u.getRol() == RolEnum.ADMIN) {
                            MenuAdmin.mostrar();
                        } else {
                            MenuCliente.mostrar();
                        }
                    }
                    break;
                case 2:
                    AuthService.registrar();
                    break;
                case 0:
                    System.out.println(Colores.BRIGHT_AMARILLO + "\n¡Hasta pronto! Gracias por elegir Cruz del Sur." + Colores.RESET);
                    correr = false;
                    break;
            }
        }
    }
}
