package cruz_del_sur.servicios;

import cruz_del_sur.datos.Almacen;
import cruz_del_sur.enums.ClaseEnum;
import cruz_del_sur.enums.EstadoEnum;
import cruz_del_sur.enums.RolEnum;
import cruz_del_sur.modelos.*;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de administración: CRUD de rutas, viajes, usuarios y reservas.
 * También genera reportes de ventas.
 */
public class AdminService {

    // ══════════════════════ GESTIÓN DE RUTAS ════════════════════════════

    public static void gestionRutas() {
        boolean salir = false;
        while (!salir) {
            ConsolaUtils.titulo("GESTIÓN DE RUTAS");
            System.out.println(Colores.AMARILLO + "1." + Colores.RESET + " Listar rutas");
            System.out.println(Colores.AMARILLO + "2." + Colores.RESET + " Crear ruta");
            System.out.println(Colores.AMARILLO + "3." + Colores.RESET + " Editar ruta");
            System.out.println(Colores.AMARILLO + "4." + Colores.RESET + " Eliminar ruta");
            System.out.println(Colores.AMARILLO + "0." + Colores.RESET + " Volver");
            System.out.print("Opción: ");
            int op = ConsolaUtils.leerOpcion(0, 4);
            switch (op) {
                case 1: listarRutas(); break;
                case 2: crearRuta();   break;
                case 3: editarRuta();  break;
                case 4: eliminarRuta();break;
                case 0: salir = true;  break;
            }
        }
    }

    private static void listarRutas() {
        System.out.println();
        if (Almacen.rutas.isEmpty()) { System.out.println(Colores.AMARILLO + "No hay rutas." + Colores.RESET); return; }
        System.out.printf("%-6s %-20s %-20s %-6s %-8s%n", "ID", "ORIGEN", "DESTINO", "HRS", "PRECIO");
        ConsolaUtils.separador();
        for (Ruta r : Almacen.rutas) {
            System.out.printf("%-6s %-20s %-20s %-6d S/%-7.2f%n",
                    r.getId(), r.getOrigen(), r.getDestino(), r.getDuracion(), r.getPrecio());
        }
    }

    private static void crearRuta() {
        ConsolaUtils.titulo("CREAR RUTA");
        try {
            String origen  = ConsolaUtils.leerTexto("Origen: ");
            String destino = ConsolaUtils.leerTexto("Destino: ");
            int    duracion = ConsolaUtils.leerEntero("Duración (horas): ");
            int    distKm   = ConsolaUtils.leerEntero("Distancia (km): ");
            double precio   = ConsolaUtils.leerDouble("Precio base (S/): ");
            String id = Almacen.generarIdRuta();
            Almacen.rutas.add(new Ruta(id, origen, destino, distKm, duracion, precio));
            ConsolaUtils.exito("Ruta " + id + " creada: " + origen + " → " + destino);
        } catch (IllegalArgumentException e) {
            ConsolaUtils.error(e.getMessage());
        }
    }

    private static void editarRuta() {
        ConsolaUtils.titulo("EDITAR RUTA");
        listarRutas();
        String id = ConsolaUtils.leerTexto("ID de ruta a editar (o 0 para cancelar): ");
        if (id.equals("0")) return;
        Ruta ruta = Almacen.buscarRutaPorId(id);
        if (ruta == null) { ConsolaUtils.error("Ruta no encontrada."); return; }

        System.out.println("Deje en blanco para mantener el valor actual.");
        try {
            String origen  = ConsolaUtils.leerTextoOpcional("Nuevo origen  [" + ruta.getOrigen()  + "]: ");
            String destino = ConsolaUtils.leerTextoOpcional("Nuevo destino [" + ruta.getDestino() + "]: ");
            String precioStr = ConsolaUtils.leerTextoOpcional("Nuevo precio  [" + ruta.getPrecio() + "]: ");
            String durStr    = ConsolaUtils.leerTextoOpcional("Nueva duración[" + ruta.getDuracion() + "]: ");

            if (!origen.isEmpty())   ruta.setOrigen(origen);
            if (!destino.isEmpty())  ruta.setDestino(destino);
            if (!precioStr.isEmpty()) ruta.setPrecio(Double.parseDouble(precioStr));
            if (!durStr.isEmpty())    ruta.setDuracion(Integer.parseInt(durStr));

            ConsolaUtils.exito("Ruta " + id + " actualizada.");
        } catch (Exception e) {
            ConsolaUtils.error("Valor inválido: " + e.getMessage());
        }
    }

    private static void eliminarRuta() {
        ConsolaUtils.titulo("ELIMINAR RUTA");
        listarRutas();
        String id = ConsolaUtils.leerTexto("ID de ruta a eliminar (o 0 para cancelar): ");
        if (id.equals("0")) return;
        Ruta ruta = Almacen.buscarRutaPorId(id);
        if (ruta == null) { ConsolaUtils.error("Ruta no encontrada."); return; }
        Almacen.rutas.remove(ruta);
        ConsolaUtils.exito("Ruta " + id + " eliminada.");
    }

    // ══════════════════════ GESTIÓN DE VIAJES ═══════════════════════════

    public static void gestionViajes() {
        boolean salir = false;
        while (!salir) {
            ConsolaUtils.titulo("GESTIÓN DE VIAJES");
            System.out.println(Colores.AMARILLO + "1." + Colores.RESET + " Listar viajes");
            System.out.println(Colores.AMARILLO + "2." + Colores.RESET + " Crear viaje");
            System.out.println(Colores.AMARILLO + "3." + Colores.RESET + " Editar viaje");
            System.out.println(Colores.AMARILLO + "4." + Colores.RESET + " Eliminar viaje");
            System.out.println(Colores.AMARILLO + "0." + Colores.RESET + " Volver");
            System.out.print("Opción: ");
            int op = ConsolaUtils.leerOpcion(0, 4);
            switch (op) {
                case 1: ViajeService.listarTodos(); break;
                case 2: crearViaje();   break;
                case 3: editarViaje();  break;
                case 4: eliminarViaje();break;
                case 0: salir = true;   break;
            }
        }
    }

    private static void crearViaje() {
        ConsolaUtils.titulo("CREAR VIAJE");
        if (Almacen.rutas.isEmpty()) { ConsolaUtils.error("No hay rutas disponibles. Crea una primero."); return; }
        if (Almacen.buses.isEmpty()) { ConsolaUtils.error("No hay buses disponibles. Crea uno primero."); return; }

        listarRutas();
        String idRuta = ConsolaUtils.leerTexto("ID de ruta: ");
        Ruta ruta = Almacen.buscarRutaPorId(idRuta);
        if (ruta == null) { ConsolaUtils.error("Ruta no encontrada."); return; }

        listarBuses();
        String placa = ConsolaUtils.leerTexto("Placa del bus: ");
        Bus bus = Almacen.buscarBusPorPlaca(placa);
        if (bus == null) { ConsolaUtils.error("Bus no encontrado."); return; }

        String fecha = ConsolaUtils.leerTexto("Fecha de salida (YYYY-MM-DD): ");
        String hora  = ConsolaUtils.leerTexto("Hora de partida (HH:MM): ");
        int asientos = ConsolaUtils.leerEntero("Asientos disponibles: ");

        try {
            String id = Almacen.generarIdViaje();
            Almacen.viajes.add(new Viaje(id, ruta, bus, fecha, hora, asientos));
            ConsolaUtils.exito("Viaje " + id + " creado: " + ruta.getOrigen() + " → " + ruta.getDestino() + " el " + fecha);
        } catch (IllegalArgumentException e) {
            ConsolaUtils.error(e.getMessage());
        }
    }

    private static void editarViaje() {
        ConsolaUtils.titulo("EDITAR VIAJE");
        ViajeService.listarTodos();
        String id = ConsolaUtils.leerTexto("ID de viaje a editar (o 0 para cancelar): ");
        if (id.equals("0")) return;
        Viaje viaje = Almacen.buscarViajePorId(id);
        if (viaje == null) { ConsolaUtils.error("Viaje no encontrado."); return; }

        System.out.println("Deje en blanco para mantener el valor actual.");
        try {
            String fecha  = ConsolaUtils.leerTextoOpcional("Nueva fecha [" + viaje.getFechaSalida() + "]: ");
            String hora   = ConsolaUtils.leerTextoOpcional("Nueva hora  [" + viaje.getHoraPartida() + "]: ");
            String asienStr = ConsolaUtils.leerTextoOpcional("Nuevos asientos [" + viaje.getAsientosDisp() + "]: ");

            if (!fecha.isEmpty())    viaje.setFechaSalida(fecha);
            if (!hora.isEmpty())     viaje.setHoraPartida(hora);
            if (!asienStr.isEmpty()) viaje.setAsientosDisp(Integer.parseInt(asienStr));

            ConsolaUtils.exito("Viaje " + id + " actualizado.");
        } catch (Exception e) {
            ConsolaUtils.error("Valor inválido: " + e.getMessage());
        }
    }

    private static void eliminarViaje() {
        ConsolaUtils.titulo("ELIMINAR VIAJE");
        ViajeService.listarTodos();
        String id = ConsolaUtils.leerTexto("ID de viaje a eliminar (o 0 para cancelar): ");
        if (id.equals("0")) return;
        Viaje viaje = Almacen.buscarViajePorId(id);
        if (viaje == null) { ConsolaUtils.error("Viaje no encontrado."); return; }
        Almacen.viajes.remove(viaje);
        ConsolaUtils.exito("Viaje " + id + " eliminado.");
    }

    // ══════════════════════ GESTIÓN DE BUSES ════════════════════════════

    public static void gestionBuses() {
        boolean salir = false;
        while (!salir) {
            ConsolaUtils.titulo("GESTIÓN DE BUSES");
            System.out.println(Colores.AMARILLO + "1." + Colores.RESET + " Listar buses");
            System.out.println(Colores.AMARILLO + "2." + Colores.RESET + " Agregar bus");
            System.out.println(Colores.AMARILLO + "3." + Colores.RESET + " Editar bus");
            System.out.println(Colores.AMARILLO + "4." + Colores.RESET + " Eliminar bus");
            System.out.println(Colores.AMARILLO + "0." + Colores.RESET + " Volver");
            System.out.print("Opción: ");
            int op = ConsolaUtils.leerOpcion(0, 4);
            switch (op) {
                case 1: listarBuses();  break;
                case 2: crearBus();     break;
                case 3: editarBus();    break;
                case 4: eliminarBus();  break;
                case 0: salir = true;   break;
            }
        }
    }

    private static void listarBuses() {
        System.out.println();
        if (Almacen.buses.isEmpty()) { System.out.println(Colores.AMARILLO + "No hay buses." + Colores.RESET); return; }
        System.out.printf("%-10s %-15s %-10s %-12s%n", "PLACA", "CLASE", "CAPACIDAD", "VAR.PRECIO");
        ConsolaUtils.separador();
        for (Bus b : Almacen.buses) {
            System.out.printf("%-10s %-15s %-10d +S/%-9.2f%n",
                    b.getPlaca(), b.getNombreClase(), b.getCapacidad(), b.getVariacionPrecio());
        }
    }

    private static void crearBus() {
        ConsolaUtils.titulo("CREAR BUS");
        try {
            String placa = ConsolaUtils.leerTexto("Placa: ");
            System.out.println("Clases: 1=ICA_EXPRESS  2=EVOLUTION  3=SUITE  4=CONFORT_SUITE");
            int claseOp = ConsolaUtils.leerOpcion(1, 4);
            ClaseEnum clase = ClaseEnum.values()[claseOp - 1];
            int    cap  = ConsolaUtils.leerEntero("Capacidad: ");
            double var  = ConsolaUtils.leerDouble("Variación de precio (+S/): ");
            Almacen.buses.add(new Bus(placa, clase, cap, var));
            ConsolaUtils.exito("Bus " + placa.toUpperCase() + " agregado.");
        } catch (IllegalArgumentException e) {
            ConsolaUtils.error(e.getMessage());
        }
    }

    private static void editarBus() {
        ConsolaUtils.titulo("EDITAR BUS");
        listarBuses();
        String placa = ConsolaUtils.leerTexto("Placa del bus a editar (o 0 para cancelar): ");
        if (placa.equals("0")) return;
        Bus bus = Almacen.buscarBusPorPlaca(placa);
        if (bus == null) { ConsolaUtils.error("Bus no encontrado."); return; }
        try {
            String capStr = ConsolaUtils.leerTextoOpcional("Nueva capacidad [" + bus.getCapacidad() + "]: ");
            String varStr = ConsolaUtils.leerTextoOpcional("Nueva variación [" + bus.getVariacionPrecio() + "]: ");
            if (!capStr.isEmpty()) bus.setCapacidad(Integer.parseInt(capStr));
            if (!varStr.isEmpty()) bus.setVariacionPrecio(Double.parseDouble(varStr));
            ConsolaUtils.exito("Bus actualizado.");
        } catch (Exception e) {
            ConsolaUtils.error("Valor inválido: " + e.getMessage());
        }
    }

    private static void eliminarBus() {
        ConsolaUtils.titulo("ELIMINAR BUS");
        listarBuses();
        String placa = ConsolaUtils.leerTexto("Placa del bus a eliminar (o 0 para cancelar): ");
        if (placa.equals("0")) return;
        Bus bus = Almacen.buscarBusPorPlaca(placa);
        if (bus == null) { ConsolaUtils.error("Bus no encontrado."); return; }
        Almacen.buses.remove(bus);
        ConsolaUtils.exito("Bus " + placa.toUpperCase() + " eliminado.");
    }

    // ══════════════════════ GESTIÓN DE USUARIOS ══════════════════════════

    public static void gestionUsuarios() {
        boolean salir = false;
        while (!salir) {
            ConsolaUtils.titulo("GESTIÓN DE USUARIOS");
            System.out.println(Colores.AMARILLO + "1." + Colores.RESET + " Listar usuarios");
            System.out.println(Colores.AMARILLO + "2." + Colores.RESET + " Ver usuario por email");
            System.out.println(Colores.AMARILLO + "3." + Colores.RESET + " Bloquear / Desbloquear usuario");
            System.out.println(Colores.AMARILLO + "4." + Colores.RESET + " Cambiar rol");
            System.out.println(Colores.AMARILLO + "0." + Colores.RESET + " Volver");
            System.out.print("Opción: ");
            int op = ConsolaUtils.leerOpcion(0, 4);
            switch (op) {
                case 1: listarUsuarios();    break;
                case 2: verUsuario();        break;
                case 3: toggleBloqueo();     break;
                case 4: cambiarRol();        break;
                case 0: salir = true;        break;
            }
        }
    }

    private static void listarUsuarios() {
        System.out.println();
        System.out.printf("%-6s %-20s %-30s %-8s %-10s%n", "ID", "NOMBRE", "EMAIL", "ROL", "ESTADO");
        ConsolaUtils.separador();
        for (Usuario u : Almacen.usuarios) {
            String estado = u.isBloqueado() ? Colores.ROJO + "BLOQUEADO" + Colores.RESET : Colores.VERDE + "ACTIVO" + Colores.RESET;
            System.out.printf("%-6s %-20s %-30s %-8s %s%n",
                    u.getId(), u.getNombre(), u.getEmail(), u.getRol(), estado);
        }
    }

    private static void verUsuario() {
        String email = ConsolaUtils.leerTexto("Email del usuario: ");
        Usuario u = Almacen.buscarUsuarioPorEmail(email);
        if (u == null) { ConsolaUtils.error("Usuario no encontrado."); return; }
        System.out.println();
        System.out.println(Colores.NEGRITA + "ID      : " + Colores.RESET + u.getId());
        System.out.println(Colores.NEGRITA + "Nombre  : " + Colores.RESET + u.getNombre());
        System.out.println(Colores.NEGRITA + "Email   : " + Colores.RESET + u.getEmail());
        System.out.println(Colores.NEGRITA + "Rol     : " + Colores.RESET + u.getRol());
        System.out.println(Colores.NEGRITA + "Bloqueado: " + Colores.RESET + u.isBloqueado());
        // Contar reservas
        long numReservas = Almacen.reservas.stream().filter(r -> r.getUsuario().getId().equals(u.getId())).count();
        System.out.println(Colores.NEGRITA + "Reservas: " + Colores.RESET + numReservas);
    }

    private static void toggleBloqueo() {
        listarUsuarios();
        String email = ConsolaUtils.leerTexto("Email del usuario: ");
        Usuario u = Almacen.buscarUsuarioPorEmail(email);
        if (u == null) { ConsolaUtils.error("Usuario no encontrado."); return; }
        u.setBloqueado(!u.isBloqueado());
        String accion = u.isBloqueado() ? "bloqueado" : "desbloqueado";
        ConsolaUtils.exito("Usuario " + u.getNombre() + " " + accion + ".");
    }

    private static void cambiarRol() {
        listarUsuarios();
        String email = ConsolaUtils.leerTexto("Email del usuario: ");
        Usuario u = Almacen.buscarUsuarioPorEmail(email);
        if (u == null) { ConsolaUtils.error("Usuario no encontrado."); return; }
        System.out.println("Rol actual: " + u.getRol());
        System.out.println("1. CLIENTE   2. ADMIN");
        System.out.print("Nuevo rol: ");
        int op = ConsolaUtils.leerOpcion(1, 2);
        u.setRol(op == 1 ? RolEnum.CLIENTE : RolEnum.ADMIN);
        ConsolaUtils.exito("Rol actualizado a " + u.getRol() + ".");
    }

    // ══════════════════════ VER RESERVAS (ADMIN) ═════════════════════════

    public static void verTodasReservas() {
        ConsolaUtils.titulo("TODAS LAS RESERVAS");
        if (Almacen.reservas.isEmpty()) { System.out.println(Colores.AMARILLO + "No hay reservas." + Colores.RESET); return; }

        System.out.printf("%-8s %-20s %-25s %-12s %-10s%n", "ID", "USUARIO", "RUTA", "FECHA", "ESTADO");
        ConsolaUtils.separador();
        for (Reserva r : Almacen.reservas) {
            System.out.printf("%-8s %-20s %-25s %-12s %-10s%n",
                    r.getId(),
                    r.getUsuario().getNombre(),
                    r.getViaje().getRuta().getOrigen() + "→" + r.getViaje().getRuta().getDestino(),
                    r.getViaje().getFechaSalida(),
                    r.getEstado());
        }
    }

    public static void cancelarReservaAdmin() {
        ConsolaUtils.titulo("CANCELAR RESERVA (ADMIN)");
        verTodasReservas();
        String id = ConsolaUtils.leerTexto("ID de reserva a cancelar (o 0 para volver): ");
        if (id.equals("0")) return;
        Reserva r = Almacen.buscarReservaPorId(id);
        if (r == null) { ConsolaUtils.error("Reserva no encontrada."); return; }
        if (r.getEstado() == EstadoEnum.CANCELADA) { ConsolaUtils.error("Ya está cancelada."); return; }
        r.setEstado(EstadoEnum.CANCELADA);
        r.getViaje().aumentarAsiento();
        ConsolaUtils.exito("Reserva " + id + " cancelada.");
    }

    public static void buscarReservaAdmin() {
        ConsolaUtils.titulo("BUSCAR RESERVA");
        System.out.println("1. Por ID de reserva   2. Por email de usuario");
        System.out.print("Opción: ");
        int op = ConsolaUtils.leerOpcion(1, 2);

        if (op == 1) {
            String id = ConsolaUtils.leerTexto("ID de reserva: ");
            Reserva r = Almacen.buscarReservaPorId(id);
            if (r == null) { ConsolaUtils.error("No encontrada."); return; }
            System.out.println(r);
        } else {
            String email = ConsolaUtils.leerTexto("Email del usuario: ");
            boolean encontrado = false;
            for (Reserva r : Almacen.reservas) {
                if (r.getUsuario().getEmail().equalsIgnoreCase(email)) {
                    System.out.println(r);
                    encontrado = true;
                }
            }
            if (!encontrado) System.out.println(Colores.AMARILLO + "No hay reservas para ese usuario." + Colores.RESET);
        }
    }

    // ══════════════════════ REPORTES ════════════════════════════════════

    public static void reportes() {
        boolean salir = false;
        while (!salir) {
            ConsolaUtils.titulo("REPORTES");
            System.out.println(Colores.AMARILLO + "1." + Colores.RESET + " Ventas totales");
            System.out.println(Colores.AMARILLO + "2." + Colores.RESET + " Ventas por ruta");
            System.out.println(Colores.AMARILLO + "3." + Colores.RESET + " Ventas por período");
            System.out.println(Colores.AMARILLO + "4." + Colores.RESET + " Resumen de usuarios");
            System.out.println(Colores.AMARILLO + "0." + Colores.RESET + " Volver");
            System.out.print("Opción: ");
            int op = ConsolaUtils.leerOpcion(0, 4);
            switch (op) {
                case 1: reporteVentasTotales();  break;
                case 2: reporteVentasPorRuta();  break;
                case 3: reporteVentasPeriodo();  break;
                case 4: reporteUsuarios();       break;
                case 0: salir = true;            break;
            }
        }
    }

    private static void reporteVentasTotales() {
        ConsolaUtils.titulo("VENTAS TOTALES");
        double total = 0;
        int    count = 0;
        for (Boleta b : Almacen.boletas) {
            total += b.getTotal();
            count++;
        }
        System.out.println(Colores.NEGRITA + "Total de boletas emitidas : " + Colores.BRIGHT_VERDE + count + Colores.RESET);
        System.out.println(Colores.NEGRITA + "Ingresos totales          : " + Colores.BRIGHT_VERDE + String.format("S/ %.2f", total) + Colores.RESET);
        long activas    = Almacen.reservas.stream().filter(r -> r.getEstado() == EstadoEnum.ACTIVA).count();
        long canceladas = Almacen.reservas.stream().filter(r -> r.getEstado() == EstadoEnum.CANCELADA).count();
        System.out.println(Colores.NEGRITA + "Reservas activas          : " + Colores.BRIGHT_VERDE   + activas    + Colores.RESET);
        System.out.println(Colores.NEGRITA + "Reservas canceladas       : " + Colores.BRIGHT_ROJO    + canceladas + Colores.RESET);
    }

    private static void reporteVentasPorRuta() {
        ConsolaUtils.titulo("VENTAS POR RUTA");
        // Agrupar por ruta
        List<String> rutasVistas = new ArrayList<>();
        for (Boleta b : Almacen.boletas) {
            String clave = b.getReserva().getViaje().getRuta().getOrigen()
                    + "→" + b.getReserva().getViaje().getRuta().getDestino();
            if (!rutasVistas.contains(clave)) rutasVistas.add(clave);
        }
        System.out.printf("%-30s %-10s %-12s%n", "RUTA", "BOLETAS", "INGRESOS");
        ConsolaUtils.separador();
        for (String ruta : rutasVistas) {
            int cnt = 0; double sum = 0;
            for (Boleta b : Almacen.boletas) {
                String c = b.getReserva().getViaje().getRuta().getOrigen()
                        + "→" + b.getReserva().getViaje().getRuta().getDestino();
                if (c.equals(ruta)) { cnt++; sum += b.getTotal(); }
            }
            System.out.printf("%-30s %-10d S/%.2f%n", ruta, cnt, sum);
        }
    }

    private static void reporteVentasPeriodo() {
        ConsolaUtils.titulo("VENTAS POR PERÍODO");
        String desde = ConsolaUtils.leerTexto("Fecha desde (YYYY-MM-DD): ");
        String hasta = ConsolaUtils.leerTexto("Fecha hasta (YYYY-MM-DD): ");
        double total = 0; int cnt = 0;
        System.out.printf("%-12s %-8s %-25s %-12s%n", "CÓDIGO", "MÉTODO", "RUTA", "TOTAL");
        ConsolaUtils.separador();
        for (Boleta b : Almacen.boletas) {
            String f = b.getFechaEmision();
            if (f.compareTo(desde) >= 0 && f.compareTo(hasta) <= 0) {
                cnt++;
                total += b.getTotal();
                String ruta = b.getReserva().getViaje().getRuta().getOrigen()
                        + "→" + b.getReserva().getViaje().getRuta().getDestino();
                System.out.printf("%-12s %-8s %-25s S/%.2f%n", b.getCodigo(), b.getMetodoPago(), ruta, b.getTotal());
            }
        }
        System.out.println();
        System.out.println(Colores.NEGRITA + "Total ventas período: " + Colores.BRIGHT_VERDE + String.format("S/ %.2f (%d boletas)", total, cnt) + Colores.RESET);
    }

    private static void reporteUsuarios() {
        ConsolaUtils.titulo("RESUMEN DE USUARIOS");
        long clientes = Almacen.usuarios.stream().filter(u -> u.getRol() == RolEnum.CLIENTE).count();
        long admins   = Almacen.usuarios.stream().filter(u -> u.getRol() == RolEnum.ADMIN).count();
        long bloqueados = Almacen.usuarios.stream().filter(Usuario::isBloqueado).count();
        System.out.println("Total usuarios  : " + Almacen.usuarios.size());
        System.out.println("Clientes        : " + clientes);
        System.out.println("Administradores : " + admins);
        System.out.println("Bloqueados      : " + bloqueados);
    }
}
