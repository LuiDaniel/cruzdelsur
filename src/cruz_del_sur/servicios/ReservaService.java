package cruz_del_sur.servicios;

import cruz_del_sur.datos.Almacen;
import cruz_del_sur.enums.EstadoEnum;
import cruz_del_sur.modelos.*;
import cruz_del_sur.utils.ConsolaUtils;
import cruz_del_sur.vistas.detalles.Colores;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Servicio de reservas: comprar, cancelar, pago, boleta.
 */
public class ReservaService {

    // ─── Comprar pasaje ───────────────────────────────────────────────────
    public static void comprarPasaje(Usuario usuario) {
        ConsolaUtils.titulo("COMPRAR PASAJE");

        String origen  = ViajeService.elegirOrigen();
        String destino = ViajeService.elegirDestino(origen);
        String fecha   = ViajeService.elegirFecha();
        Viaje  viaje   = ViajeService.buscarYSeleccionarViaje(origen, destino, fecha);

        if (viaje == null) return;

        double precio = viaje.getPrecioFinal();
        boolean pagado = procesarPago(precio);
        if (!pagado) {
            System.out.println(Colores.ROJO + "❌ Pago cancelado. No se generó la reserva." + Colores.RESET);
            return;
        }

        // Crear reserva
        String idReserva = Almacen.generarIdReserva();
        Reserva reserva  = new Reserva(idReserva, usuario, viaje, LocalDate.now().toString());
        Almacen.reservas.add(reserva);
        viaje.reducirAsiento();

        // Crear boleta
        String idBoleta = Almacen.generarIdBoleta();
        Boleta boleta   = new Boleta(idBoleta, reserva, precio, 0.0, LocalDate.now().toString(), ultimoMetodoPago);
        Almacen.boletas.add(boleta);

        imprimirBoleta(boleta);
        exportarBoleta(boleta);
    }

    // ─── Ver mis reservas ─────────────────────────────────────────────────
    public static void verMisReservas(Usuario usuario) {
        ConsolaUtils.titulo("MIS RESERVAS");
        boolean hayAlguna = false;
        for (Reserva r : Almacen.reservas) {
            if (r.getUsuario().getId().equals(usuario.getId())) {
                hayAlguna = true;
                System.out.printf("%s%-8s%s %-25s %-12s %s%s%s%n",
                        Colores.AMARILLO, r.getId(), Colores.RESET,
                        r.getViaje().getRuta().getOrigen() + " → " + r.getViaje().getRuta().getDestino(),
                        r.getViaje().getFechaSalida(),
                        estadoColor(r.getEstado()), r.getEstado(), Colores.RESET);
            }
        }
        if (!hayAlguna) System.out.println(Colores.AMARILLO + "No tienes reservas." + Colores.RESET);
    }

    // ─── Ver mis boletas ──────────────────────────────────────────────────
    public static void verMisBoletas(Usuario usuario) {
        ConsolaUtils.titulo("MIS BOLETAS");
        boolean hayAlguna = false;
        for (Boleta b : Almacen.boletas) {
            if (b.getReserva().getUsuario().getId().equals(usuario.getId())) {
                hayAlguna = true;
                imprimirBoleta(b);
            }
        }
        if (!hayAlguna) System.out.println(Colores.AMARILLO + "No tienes boletas." + Colores.RESET);
    }

    // ─── Cancelar reserva (cliente) ───────────────────────────────────────
    public static void cancelarMiReserva(Usuario usuario) {
        ConsolaUtils.titulo("CANCELAR RESERVA");
        verMisReservas(usuario);

        String idReserva = ConsolaUtils.leerTexto(Colores.BRIGHT_CYAN + "ID de reserva a cancelar (o 0 para volver): " + Colores.RESET);
        if (idReserva.equals("0")) return;

        Reserva reserva = Almacen.buscarReservaPorId(idReserva);
        if (reserva == null || !reserva.getUsuario().getId().equals(usuario.getId())) {
            ConsolaUtils.error("Reserva no encontrada.");
            return;
        }
        if (reserva.getEstado() == EstadoEnum.CANCELADA) {
            ConsolaUtils.error("Esa reserva ya está cancelada.");
            return;
        }
        reserva.setEstado(EstadoEnum.CANCELADA);
        reserva.getViaje().aumentarAsiento();
        ConsolaUtils.exito("Reserva " + idReserva + " cancelada.");
    }

    // ─── Pago ─────────────────────────────────────────────────────────────
    private static String ultimoMetodoPago = "Efectivo";

    public static boolean procesarPago(double monto) {
        System.out.println();
        System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA +
                "\n═══════════════════════════════════════\n" +
                "            MÉTODOS DE PAGO           \n" +
                "═══════════════════════════════════════" + Colores.RESET);
        System.out.println(Colores.BRIGHT_VERDE + "💰 MONTO A PAGAR: S/ " + String.format("%.2f", monto) + Colores.RESET);
        System.out.println(Colores.BRIGHT_CYAN   + "1️⃣  Tarjeta"  + Colores.RESET);
        System.out.println(Colores.BRIGHT_MORADO + "2️⃣  Yape"     + Colores.RESET);
        System.out.println(Colores.BRIGHT_AMARILLO + "3️⃣  Efectivo" + Colores.RESET);
        System.out.print("Seleccione: ");
        int op = ConsolaUtils.leerOpcion(1, 3);
        switch (op) {
            case 1: ultimoMetodoPago = "Tarjeta";  return pagarTarjeta(monto);
            case 2: ultimoMetodoPago = "Yape";     return pagarYape(monto);
            case 3: ultimoMetodoPago = "Efectivo"; return pagarEfectivo(monto);
            default: return false;
        }
    }

    private static boolean pagarTarjeta(double monto) {
        Scanner sc = ConsolaUtils.getSc();
        System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA +
                "\n═══════ PASARELA DE PAGO VISA ═══════" + Colores.RESET);
        System.out.println(Colores.BRIGHT_VERDE + "💳 Monto: S/ " + String.format("%.2f", monto) + Colores.RESET);
        System.out.println(Colores.AMARILLO + "(Escriba X para cancelar)" + Colores.RESET);

        while (true) {
            try {
                System.out.print(Colores.BRIGHT_CYAN   + "💳 Número (16 dígitos): "  + Colores.RESET); String num = sc.nextLine().trim().replace(" ",""); if (num.equalsIgnoreCase("X")) return false;
                System.out.print(Colores.BRIGHT_VERDE  + "👤 Titular: "              + Colores.RESET); String tit = sc.nextLine().trim(); if (tit.equalsIgnoreCase("X")) return false;
                System.out.print(Colores.BRIGHT_AMARILLO + "📅 Vencimiento (MM/AA): "+ Colores.RESET); String ven = sc.nextLine().trim(); if (ven.equalsIgnoreCase("X")) return false;
                System.out.print(Colores.BRIGHT_MORADO + "🔐 CVV: "                 + Colores.RESET); String cvv = sc.nextLine().trim(); if (cvv.equalsIgnoreCase("X")) return false;
                new Tarjeta(num, tit, ven, cvv); // lanza excepción si inválida
                System.out.println(Colores.BG_VERDE + Colores.BLANCO + Colores.NEGRITA + " ✔ PAGO APROBADO " + Colores.RESET);
                return true;
            } catch (IllegalArgumentException e) {
                ConsolaUtils.error(e.getMessage());
            }
        }
    }

    private static boolean pagarYape(double monto) {
        Scanner sc = ConsolaUtils.getSc();
        System.out.println(Colores.BG_MORADO + Colores.BLANCO + Colores.NEGRITA +
                "\n═══════════ PAGO CON YAPE ═══════════" + Colores.RESET);
        System.out.println(Colores.BRIGHT_VERDE + "📱 Monto: S/ " + String.format("%.2f", monto) + Colores.RESET);
        while (true) {
            System.out.print(Colores.BRIGHT_CYAN + "📞 Número de celular: " + Colores.RESET);
            String cel = sc.nextLine().trim();
            if (cel.equalsIgnoreCase("X")) return false;
            if (!cel.matches("\\d{9}")) { ConsolaUtils.error("El número debe tener 9 dígitos."); continue; }
            System.out.print(Colores.BRIGHT_AMARILLO + "🔢 Código de confirmación: " + Colores.RESET);
            String codigo = sc.nextLine().trim();
            if (codigo.equalsIgnoreCase("X")) return false;
            System.out.println(Colores.BG_VERDE + Colores.BLANCO + Colores.NEGRITA + " ✔ PAGO APROBADO " + Colores.RESET);
            return true;
        }
    }

    private static boolean pagarEfectivo(double monto) {
        System.out.println(Colores.BG_AMARILLO + Colores.NEGRO + Colores.NEGRITA +
                "\n════════ PAGO EN EFECTIVO ════════" + Colores.RESET);
        System.out.println(Colores.BRIGHT_VERDE + "💵 Monto: S/ " + String.format("%.2f", monto) + Colores.RESET);
        try {
            double entregado = ConsolaUtils.leerDouble(Colores.BRIGHT_CYAN + "💰 Dinero entregado: " + Colores.RESET);
            if (entregado < monto) { ConsolaUtils.error("Dinero insuficiente."); return false; }
            System.out.println(Colores.BG_VERDE + Colores.BLANCO + Colores.NEGRITA + " ✔ PAGO APROBADO " + Colores.RESET);
            System.out.println(Colores.BRIGHT_VERDE + "💸 Vuelto: S/ " + String.format("%.2f", entregado - monto) + Colores.RESET);
            return true;
        } catch (Exception e) {
            ConsolaUtils.error("Error al procesar efectivo.");
            return false;
        }
    }

    // ─── Imprimir boleta ──────────────────────────────────────────────────
    public static void imprimirBoleta(Boleta boleta) {
        Reserva res = boleta.getReserva();
        Usuario usu = res.getUsuario();
        Viaje   via = res.getViaje();

        System.out.println();
        System.out.println(Colores.BRIGHT_AZUL + Colores.NEGRITA + "════════════════════════════════════════════════════" + Colores.RESET);
        System.out.println(Colores.NEGRITA + Colores.BRIGHT_BLANCO + "                   CRUZ DEL SUR" + Colores.RESET);
        System.out.println(Colores.BRIGHT_AMARILLO + "              El Placer de Viajar en Bus!" + Colores.RESET);
        System.out.println(Colores.BRIGHT_NEGRO    + "           TRANSPORTES CRUZ DEL SUR S.A.C." + Colores.RESET);
        System.out.println(Colores.BRIGHT_NEGRO    + "RUC: 20100227461" + Colores.RESET);
        System.out.println(Colores.NEGRITA + Colores.BRIGHT_BLANCO + "BOLETA DE VENTA ELECTRÓNICA" + Colores.RESET);
        System.out.println(Colores.CYAN + "────────────────────────────────────────────────────" + Colores.RESET);
        System.out.println(Colores.NEGRITA + Colores.AMARILLO + "DATOS DEL CLIENTE" + Colores.RESET);
        System.out.println("ID Usuario : " + usu.getId());
        System.out.println("NOMBRE     : " + usu.getNombre());
        System.out.println("CORREO     : " + usu.getEmail());
        System.out.println();
        System.out.println(Colores.NEGRITA + Colores.AMARILLO + "DETALLE DEL VIAJE" + Colores.RESET);
        System.out.println("SERVICIO   : Transporte Terrestre");
        System.out.println("RUTA       : " + via.getRuta().getOrigen() + " → " + via.getRuta().getDestino());
        System.out.println("BUS        : " + via.getBus().getNombreClase() + " | Placa: " + via.getBus().getPlaca());
        System.out.println("FECHA      : " + via.getFechaSalida() + " " + via.getHoraPartida());
        System.out.println("RESERVA    : " + res.getId());
        System.out.println("PAGO       : " + boleta.getMetodoPago());
        System.out.println();
        System.out.println(Colores.CYAN + "────────────────────────────────────────────────────" + Colores.RESET);
        System.out.println(Colores.NEGRITA + Colores.AMARILLO + "RESUMEN DE PAGO" + Colores.RESET);
        System.out.printf("SUBTOTAL   : S/ %.2f%n", boleta.getPrecio());
        System.out.printf("IGV (18%%)  : S/ %.2f%n", boleta.getIgv());
        System.out.printf("DESCUENTO  : S/ %.2f%n", boleta.getDescuento());
        System.out.println();
        System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA +
                " TOTAL A PAGAR : S/ " + String.format("%.2f", boleta.getTotal()) + " " + Colores.RESET);
        System.out.println();
        System.out.println(Colores.CYAN + "════════════════════════════════════════════════════" + Colores.RESET);
        System.out.println(Colores.BRIGHT_VERDE + "         ¡Gracias por viajar con nosotros!" + Colores.RESET);
        System.out.println();
    }

    // ─── Exportar boleta ──────────────────────────────────────────────────
    public static void exportarBoleta(Boleta boleta) {
    Reserva res = boleta.getReserva();
    Usuario usu = res.getUsuario();
    Viaje via = res.getViaje();
    
    // Nombre del archivo
    String nombreArchivo = "boleta_" + res.getId() + ".txt";

    // Usamos PrintWriter
    try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
        
        writer.println("════════════════════════════════════════════════════");
        writer.println("                  CRUZ DEL SUR");
        writer.println("            El Placer de Viajar en Bus!");
        writer.println("         TRANSPORTES CRUZ DEL SUR S.A.C.");
        writer.println("RUC: 20100227461");
        writer.println("BOLETA DE VENTA ELECTRÓNICA");
        writer.println("────────────────────────────────────────────────────");
        writer.println("DATOS DEL CLIENTE");
        writer.println("ID Usuario : " + usu.getId());
        writer.println("NOMBRE     : " + usu.getNombre());
        writer.println("CORREO     : " + usu.getEmail());
        writer.println();
        writer.println("DETALLE DEL VIAJE");
        writer.println("SERVICIO   : Transporte Terrestre");
        writer.println("RUTA       : " + via.getRuta().getOrigen() + " → " + via.getRuta().getDestino());
        writer.println("BUS        : " + via.getBus().getNombreClase() + " | Placa: " + via.getBus().getPlaca());
        writer.println("FECHA      : " + via.getFechaSalida() + " " + via.getHoraPartida());
        writer.println("RESERVA    : " + res.getId());
        writer.println("PAGO       : " + boleta.getMetodoPago());
        writer.println();
        writer.println("────────────────────────────────────────────────────");
        writer.println("RESUMEN DE PAGO");
        writer.printf("SUBTOTAL   : S/ %.2f%n", boleta.getPrecio());
        writer.printf("IGV (18%%)  : S/ %.2f%n", boleta.getIgv());
        writer.printf("DESCUENTO  : S/ %.2f%n", boleta.getDescuento());
        writer.println();
        writer.println(" TOTAL A PAGAR : S/ " + String.format("%.2f", boleta.getTotal()));
        writer.println();
        writer.println("════════════════════════════════════════════════════");
        writer.println("          ¡Gracias por viajar con nosotros!");
        
        System.out.println("Archivo generado correctamente: " + nombreArchivo);
        
    } catch (IOException e) {
        System.err.println("Error al generar el archivo: " + e.getMessage());
    }
}

    // ─── Helper ───────────────────────────────────────────────────────────
    private static String estadoColor(EstadoEnum e) {
        switch (e) {
            case ACTIVA:     return Colores.BRIGHT_VERDE;
            case CANCELADA:  return Colores.BRIGHT_ROJO;
            case COMPLETADA: return Colores.BRIGHT_AZUL;
            default:         return Colores.RESET;
        }
    }
}
