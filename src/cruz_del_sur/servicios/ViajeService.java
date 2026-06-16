package cruz_del_sur.servicios;

import cruz_del_sur.datos.Almacen;
import cruz_del_sur.modelos.Ruta;
import cruz_del_sur.modelos.Viaje;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Servicio de viajes: búsqueda y listado.
 */
public class ViajeService {

    // ─── Elegir origen ────────────────────────────────────────────────────
    public static String elegirOrigen() {
        System.out.println(Colores.BG_NEGRO + Colores.NEGRITA + "─── ORÍGENES DISPONIBLES ───" + Colores.RESET);

        Set<String> set = new LinkedHashSet<>();
        for (Ruta r : Almacen.rutas) set.add(r.getOrigen());
        List<String> lista = new ArrayList<>(set);

        for (int i = 0; i < lista.size(); i++) {
            System.out.println(Colores.AMARILLO + (i + 1) + ". " + Colores.VERDE + lista.get(i) + Colores.RESET);
        }
        System.out.print("Seleccione origen: ");
        int op = ConsolaUtils.leerOpcion(1, lista.size());
        return lista.get(op - 1);
    }

    // ─── Elegir destino ───────────────────────────────────────────────────
    public static String elegirDestino(String origen) {
        System.out.println(Colores.BG_NEGRO + Colores.NEGRITA + "─── DESTINOS DESDE " + origen.toUpperCase() + " ───" + Colores.RESET);

        List<String> destinos = new ArrayList<>();
        for (Ruta r : Almacen.rutas) {
            if (r.getOrigen().equalsIgnoreCase(origen)) destinos.add(r.getDestino());
        }
        for (int i = 0; i < destinos.size(); i++) {
            System.out.println(Colores.AMARILLO + (i + 1) + ". " + Colores.VERDE + destinos.get(i) + Colores.RESET);
        }
        System.out.print("Seleccione destino: ");
        int op = ConsolaUtils.leerOpcion(1, destinos.size());
        return destinos.get(op - 1);
    }

    // ─── Elegir fecha ─────────────────────────────────────────────────────
    public static String elegirFecha() {
        System.out.println(Colores.BG_NEGRO + Colores.NEGRITA + "─── ¿CUÁNDO VIAJAS? ───" + Colores.RESET);
        System.out.println(Colores.AMARILLO + "1. " + Colores.MORADO + "Hoy (2026-06-15)"    + Colores.RESET);
        System.out.println(Colores.AMARILLO + "2. " + Colores.MORADO + "Mañana (2026-06-16)" + Colores.RESET);
        System.out.println(Colores.AMARILLO + "3. " + Colores.MORADO + "Ingresar fecha"      + Colores.RESET);
        System.out.print("Seleccione: ");
        int op = ConsolaUtils.leerOpcion(1, 3);
        if (op == 1) return "2026-06-15";
        if (op == 2) return "2026-06-16";
        return ConsolaUtils.leerTexto(Colores.CYAN + "Fecha (YYYY-MM-DD): " + Colores.RESET);
    }

    // ─── Buscar y mostrar viajes disponibles ──────────────────────────────
    public static Viaje buscarYSeleccionarViaje(String origen, String destino, String fecha) {
        List<Viaje> disponibles = new ArrayList<>();
        for (Viaje v : Almacen.viajes) {
            if (v.getRuta().getOrigen().equalsIgnoreCase(origen)
                    && v.getRuta().getDestino().equalsIgnoreCase(destino)
                    && v.getFechaSalida().equalsIgnoreCase(fecha)
                    && v.getAsientosDisp() > 0) {
                disponibles.add(v);
            }
        }

        if (disponibles.isEmpty()) {
            // Mostrar todos los viajes de esa ruta aunque no coincida la fecha
            System.out.println(Colores.AMARILLO + "⚠ No hay viajes para esa fecha. Mostrando viajes disponibles en esa ruta:" + Colores.RESET);
            for (Viaje v : Almacen.viajes) {
                if (v.getRuta().getOrigen().equalsIgnoreCase(origen)
                        && v.getRuta().getDestino().equalsIgnoreCase(destino)
                        && v.getAsientosDisp() > 0) {
                    disponibles.add(v);
                }
            }
        }

        if (disponibles.isEmpty()) {
            System.out.println(Colores.ROJO + "❌ No hay viajes disponibles para esa ruta." + Colores.RESET);
            return null;
        }

        System.out.println();
        System.out.println(Colores.BG_NEGRO + Colores.NEGRITA + "─── VIAJES DISPONIBLES ───" + Colores.RESET);
        for (int i = 0; i < disponibles.size(); i++) {
            Viaje v = disponibles.get(i);
            System.out.printf("%s%d.%s %s%-14s%s | %s%-10s%s | Hora: %s%s%s | Asientos: %s%d%s | Precio: %sS/%.2f%s%n",
                    Colores.AMARILLO, i + 1, Colores.RESET,
                    Colores.MORADO, v.getBus().getNombreClase(), Colores.RESET,
                    Colores.CYAN, v.getFechaSalida(), Colores.RESET,
                    Colores.BRIGHT_CYAN, v.getHoraPartida(), Colores.RESET,
                    Colores.VERDE, v.getAsientosDisp(), Colores.RESET,
                    Colores.BRIGHT_VERDE, v.getPrecioFinal(), Colores.RESET);
        }
        System.out.print("Seleccione viaje: ");
        int op = ConsolaUtils.leerOpcion(1, disponibles.size());
        return disponibles.get(op - 1);
    }

    // ─── Listar todos los viajes (admin) ──────────────────────────────────
    public static void listarTodos() {
        if (Almacen.viajes.isEmpty()) {
            System.out.println(Colores.AMARILLO + "No hay viajes registrados." + Colores.RESET);
            return;
        }
        System.out.println();
        System.out.printf("%-6s %-20s %-12s %-7s %-14s %-10s%n",
                "ID", "RUTA", "FECHA", "HORA", "BUS", "ASIENTOS");
        ConsolaUtils.separador();
        for (Viaje v : Almacen.viajes) {
            System.out.printf("%-6s %-20s %-12s %-7s %-14s %-10d%n",
                    v.getId(),
                    v.getRuta().getOrigen() + "→" + v.getRuta().getDestino(),
                    v.getFechaSalida(),
                    v.getHoraPartida(),
                    v.getBus().getNombreClase(),
                    v.getAsientosDisp());
        }
    }
}
