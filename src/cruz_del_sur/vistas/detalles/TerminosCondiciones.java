package cruz_del_sur.vistas.detalles;

import cruz_del_sur.utils.ConsolaUtils;

public class TerminosCondiciones {

    public static void mostrar() {
        System.out.println();
        System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA + " TÉRMINOS Y CONDICIONES " + Colores.RESET);
        System.out.println(Colores.AMARILLO + "1." + Colores.RESET + " T&C - Programa Viajemos (Vigente hasta el 11.08.25)");
        System.out.println(Colores.AMARILLO + "2." + Colores.RESET + " T&C - Código de descuento Banco Falabella - 15%");
        System.out.println(Colores.AMARILLO + "3." + Colores.RESET + " T&C - BBVA - 15%");
        System.out.println(Colores.AMARILLO + "4." + Colores.RESET + " T&C - BUSHOTEL");
        System.out.println(Colores.AMARILLO + "5." + Colores.RESET + " T&C - RETORNO20");
        System.out.println(Colores.AMARILLO + "6." + Colores.RESET + " T&C - Migración Viajeros a Pasajero Frecuente");
        System.out.println(Colores.AMARILLO + "7." + Colores.RESET + " T&C Promoción: Arequipa desde S/99");
        System.out.println(Colores.AMARILLO + "0." + Colores.RESET + " Volver");
        System.out.print("Elige una opción: ");
        //6
        int op = ConsolaUtils.leerOpcion(0, 7);
        mostrarDetalle(op);
    }

    private static void mostrarDetalle(int op) {
        switch (op) {
            case 1:
                System.out.println("\n" + Colores.NEGRITA + "Programa Viajemos" + Colores.RESET);
                System.out.println("1. Programa de fidelidad exclusivo para clientes Cruz del Sur.");
                System.out.println("2. Registro en web u oficinas comerciales.");
                System.out.println("3. Acumula puntos canjeables por descuentos y servicios.");
                System.out.println("4. Puntos vigentes por 24 meses desde su acumulación.");
                System.out.println("5. Cruz del Sur puede modificar el programa sin previo aviso.");
                break;
            case 2:
                System.out.println("\n" + Colores.NEGRITA + "Banco Falabella - 15%" + Colores.RESET);
                System.out.println("1. 15% de descuento en pasajes por web oficial.");
                System.out.println("2. Código ingresado al momento de la compra en línea.");
                System.out.println("3. Solo para titulares de tarjetas Falabella. No acumulable.");
                System.out.println("4. Vigencia según lo especificado por el banco.");
                System.out.println("5. Cruz del Sur puede cancelar la promoción sin previo aviso.");
                break;
            case 3:
                System.out.println("\n" + Colores.NEGRITA + "BBVA - 15%" + Colores.RESET);
                System.out.println("1. 15% de descuento en pasajes nacionales ida/vuelta.");
                System.out.println("2. Válido en servicio Ica Line y 2do piso de Suite y Evolution.");
                System.out.println("3. Compras por web ingresando el cupón.");
                System.out.println("4. No acumulable con otras promociones.");
                System.out.println("5. Máximo 05 pasajes por tarjeta.");
                break;
            case 4:
                System.out.println("\n" + Colores.NEGRITA + "BUSHOTEL" + Colores.RESET);
                System.out.println("1. 15% de descuento en viajes nacionales ida y/o vuelta.");
                System.out.println("2. Válido del 30.05.2026 al 13.12.2026.");
                System.out.println("3. No acumulable con otras promociones.");
                System.out.println("4. Válido en Ica Line, Suite y Evolution.");
                System.out.println("5. Compras solo por web ingresando el cupón.");
                break;
            case 5:
                System.out.println("\n" + Colores.NEGRITA + "RETORNO20" + Colores.RESET);
                System.out.println("1. 20% de descuento en pasajes de retorno a nivel nacional.");
                System.out.println("2. Compras por web con código enviado por SMS.");
                System.out.println("3. Válido del 20 de mayo al 31 de octubre del 2026.");
                System.out.println("4. Válido en Ica Line y 2do piso de Suite y Evolution.");
                System.out.println("5. No acumulable con otras promociones.");
                break;
            case 6:
                System.out.println("\n" + Colores.NEGRITA + "Migración Viajeros → Pasajero Frecuente" + Colores.RESET);
                System.out.println("1. Vigencia: 180 días desde recibida la comunicación.");
                System.out.println("2. Máximo 5 boletos.");
                System.out.println("3. No acumulable con otras promociones.");
                System.out.println("4. Enviar correo a servicioalcliente@cruzdelsur.com.pe 7 días antes.");
                System.out.println("5. Válido en Suite, Evolution e Ica Express.");
                break;
            case 7:
                System.out.println("\n" + Colores.NEGRITA + "Arequipa desde S/99" + Colores.RESET);
                System.out.println("1. Válido para viajes de ida del 1 al 30 de junio del 2026.");
                System.out.println("2. Stock sujeto a disponibilidad de asientos.");
                System.out.println("3. Tarifa aplica solo para servicio Evolution.");
                System.out.println("4. Válido solo por web.");
                System.out.println("5. No acumulable con otras promociones.");
                break;
            default:
                break;
        }
    }
}
