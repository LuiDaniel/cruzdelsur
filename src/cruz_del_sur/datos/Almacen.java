package cruz_del_sur.datos;

import cruz_del_sur.enums.ClaseEnum;
import cruz_del_sur.enums.RolEnum;
import cruz_del_sur.modelos.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/**
 * Almacén central en memoria (colecciones Java).
 * Reemplaza la clase Datos con records estáticos.
 */
public class Almacen {

    // ─── Colecciones ───────────────────────────────────────────────────────
    public static LinkedHashSet<Usuario>  usuarios  = new LinkedHashSet<>(); //eS UNA LISTA DE USUASRIOS, USAMOS HASH PARA ....
    public static ArrayList<Ruta>         rutas     = new ArrayList<>();
    public static ArrayList<Bus>          buses     = new ArrayList<>();
    public static ArrayList<Viaje>        viajes    = new ArrayList<>();
    public static ArrayList<Reserva>      reservas  = new ArrayList<>();
    public static ArrayList<Boleta>       boletas   = new ArrayList<>();

    // ─── Contadores para IDs ───────────────────────────────────────────────
    private static int contadorUsuario  = 1;
    private static int contadorRuta     = 1;
    private static int contadorViaje    = 1;
    private static int contadorReserva  = 1;
    private static int contadorBoleta   = 1;

    public static String generarIdUsuario()  { return "U" + String.format("%03d", contadorUsuario++); }
    public static String generarIdRuta()     { return "R" + String.format("%03d", contadorRuta++); }
    public static String generarIdViaje()    { return "V" + String.format("%03d", contadorViaje++); }
    public static String generarIdReserva()  { return "RES" + String.format("%04d", contadorReserva++); }
    public static String generarIdBoleta()   { return "BOL" + String.format("%04d", contadorBoleta++); }

    // ─── Inicialización de datos ───────────────────────────────────────────
    static {
        inicializarUsuarios();
        inicializarBuses();
        inicializarRutas();
        inicializarViajes();
    }

    private static void inicializarUsuarios() { //Usuarios por defecto para pruebas
        usuarios.add(new Usuario(generarIdUsuario(), "Administrador", "admin@cruzdelsur.com", "admin123", RolEnum.ADMIN));
        usuarios.add(new Usuario(generarIdUsuario(), "Luis Daniel",   "luis@gmail.com",        "1234",     RolEnum.CLIENTE));
    }

    private static void inicializarBuses() {
        buses.add(new Bus("ABC-001", ClaseEnum.ICA_EXPRESS,   135, 10));
        buses.add(new Bus("DEF-002", ClaseEnum.EVOLUTION,     160, 20));
        buses.add(new Bus("GHI-003", ClaseEnum.SUITE,         160, 47));
        buses.add(new Bus("JKL-004", ClaseEnum.CONFORT_SUITE, 180, 67));
    }

    private static void inicializarRutas() {
        // (id se genera automáticamente)
        String[][] datos = {
            {"Lima",             "Arequipa",         "16",  "70"},
            {"Arequipa",         "Lima",             "16",  "70"},
            {"Lima",             "Cusco",            "22", "120"},
            {"Cusco",            "Lima",             "22", "120"},
            {"Lima",             "Huancayo",         "7",   "60"},
            {"Huancayo",         "Lima",             "7",   "60"},
            {"Lima",             "Tacna",            "20", "140"},
            {"Tacna",            "Lima",             "20", "140"},
            {"Lima",             "Puno",             "21", "130"},
            {"Puno",             "Lima",             "21", "130"},
            {"Lima",             "Ayacucho",         "10",  "80"},
            {"Ayacucho",         "Lima",             "10",  "80"},
            {"Arequipa",         "Juliaca",          "5",   "45"},
            {"Juliaca",          "Arequipa",         "5",   "45"},
            {"Arequipa",         "Tacna",            "6",   "55"},
            {"Tacna",            "Arequipa",         "6",   "55"},
            {"Arequipa",         "Cusco",            "10",  "80"},
            {"Cusco",            "Arequipa",         "10",  "80"},
            {"Arequipa",         "Moquegua",         "3",   "35"},
            {"Moquegua",         "Arequipa",         "3",   "35"},
            {"Cusco",            "Puno",             "7",   "75"},
            {"Puno",             "Cusco",            "7",   "75"},
            {"Cusco",            "Abancay",          "4",   "40"},
            {"Abancay",          "Cusco",            "4",   "40"},
            {"Cusco",            "Puerto Maldonado", "10",  "90"},
            {"Puerto Maldonado", "Cusco",            "10",  "90"},
            {"Puno",             "Juliaca",          "1",   "20"},
            {"Juliaca",          "Puno",             "1",   "20"},
            {"Puno",             "Tacna",            "8",   "65"},
            {"Tacna",            "Puno",             "8",   "65"},
            {"Huancayo",         "Ayacucho",         "6",   "50"},
            {"Ayacucho",         "Huancayo",         "6",   "50"},
            {"Huancayo",         "Huánuco",          "7",   "55"},
            {"Huánuco",          "Huancayo",         "7",   "55"},
            {"Tacna",            "Moquegua",         "2",   "30"},
            {"Moquegua",         "Tacna",            "2",   "30"},
            {"Tacna",            "Ilo",              "2",   "40"},
            {"Ilo",              "Tacna",            "2",   "40"},
            {"Ayacucho",         "Abancay",          "8",   "45"},
            {"Abancay",          "Ayacucho",         "8",   "45"},
            {"Ayacucho",         "Cusco",            "12",  "85"},
            {"Cusco",            "Ayacucho",         "12",  "85"},
            {"Juliaca",          "Cusco",            "6",   "70"},
            {"Cusco",            "Juliaca",          "6",   "70"},
            {"Moquegua",         "Ilo",              "1",   "25"},
            {"Ilo",              "Moquegua",         "1",   "25"},
            {"Huánuco",          "Lima",             "9",   "75"},
            {"Lima",             "Huánuco",          "9",   "75"},
            {"Abancay",          "Arequipa",         "9",   "60"},
            {"Arequipa",         "Abancay",          "9",   "60"},
            {"Puerto Maldonado", "Puno",             "12", "100"},
            {"Puno",             "Puerto Maldonado", "12", "100"},
            {"Ilo",              "Arequipa",         "4",   "50"},
            {"Arequipa",         "Ilo",              "4",   "50"},
        };
        for (String[] d : datos) {
            int dur = Integer.parseInt(d[2]);
            int dist = dur * 80; // estimación km
            double precio = Double.parseDouble(d[3]);
            rutas.add(new Ruta(generarIdRuta(), d[0], d[1], dist, dur, precio));
        }
    }

    private static void inicializarViajes() {
        // Generamos viajes de muestra combinando rutas y buses
        String[] fechas = {"2026-06-20", "2026-06-21", "2026-06-22"};
        String[] horas  = {"08:00", "14:00", "22:00"};

        int rutaIdx = 0;
        for (String fecha : fechas) {
            for (String hora : horas) {
                if (rutaIdx >= rutas.size()) break;
                Ruta ruta = rutas.get(rutaIdx);
                Bus  bus  = buses.get(rutaIdx % buses.size());
                viajes.add(new Viaje(generarIdViaje(), ruta, bus, fecha, hora, bus.getCapacidad()));
                rutaIdx += 3;
            }
        }
    }

    // ─── Helpers de búsqueda ──────────────────────────────────────────────
    public static Usuario buscarUsuarioPorEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) return u;
        }
        return null;
    }

    public static Ruta buscarRutaPorId(String id) {
        for (Ruta r : rutas) {
            if (r.getId().equalsIgnoreCase(id)) return r;
        }
        return null;
    }

    public static Viaje buscarViajePorId(String id) {
        for (Viaje v : viajes) {
            if (v.getId().equalsIgnoreCase(id)) return v;
        }
        return null;
    }

    public static Reserva buscarReservaPorId(String id) {
        for (Reserva r : reservas) {
            if (r.getId().equalsIgnoreCase(id)) return r;
        }
        return null;
    }

    public static Bus buscarBusPorPlaca(String placa) {
        for (Bus b : buses) {
            if (b.getPlaca().equalsIgnoreCase(placa)) return b;
        }
        return null;
    }
}
