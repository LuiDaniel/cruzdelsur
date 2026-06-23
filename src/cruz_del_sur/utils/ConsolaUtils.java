package cruz_del_sur.utils;

import cruz_del_sur.vistas.detalles.Colores;

import java.util.Scanner;

/**
 * Utilidades de consola: validación de entradas, pausas, etc.
 */
public class ConsolaUtils {

    private static final Scanner sc = new Scanner(System.in);

    public static Scanner getSc() { return sc; }

    /** Lee un entero válido dentro del rango [min, max]. */
    // 1. iniciar sesion
    // 2. registrarse
    // 1
    // leerOpcion(1,2)
    // 
    public static int leerOpcion(int min, int max) { 
        int opcion = 0;
        boolean valido = false;
        while (!valido) {
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer
                if (opcion >= min && opcion <= max) {
                    valido = true;
                } else {
                    System.out.println(Colores.ROJO + "Opción inválida. Ingrese entre " + min + " y " + max + "." + Colores.RESET);
                }
            } else {
                System.out.println(Colores.ROJO + "Debe ingresar un número." + Colores.RESET);
                sc.nextLine();
            }
        }
        return opcion;
    }

    /** Lee una línea de texto no vacía. */
    public static String leerTexto(String prompt) {
        String valor = "";
        while (valor.isEmpty()) {
            System.out.print(prompt); 
            valor = sc.nextLine().trim(); 
            if (valor.isEmpty()) System.out.println(Colores.ROJO + "Este campo no puede estar vacío." + Colores.RESET);
        }
        return valor;
    }

    /** Lee una línea de texto (puede estar vacía). */
    public static String leerTextoOpcional(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    /** Lee un double válido. */
    public static double leerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double valor = sc.nextDouble();
                sc.nextLine();
                return valor;
            } else {
                System.out.println(Colores.ROJO + "Debe ingresar un número." + Colores.RESET);
                sc.nextLine();
            }
        }
    }

    /** Lee un entero sin rango específico. */
    public static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int v = sc.nextInt();
                sc.nextLine();
                return v;
            } else {
                System.out.println(Colores.ROJO + "Debe ingresar un número entero." + Colores.RESET);
                sc.nextLine();
            }
        }
    }

    /** Pausa esperando Enter. */
    public static void pausar() {
        System.out.println(Colores.BRIGHT_NEGRO + "\nPresione ENTER para continuar..." + Colores.RESET);
        sc.nextLine();
    }

    // Imprime separador decorativo. 
    public static void separador() {
        System.out.println(Colores.CYAN + "────────────────────────────────────────────────────" + Colores.RESET);
    }

    // Imprime un título enmarcado. 
    public static void titulo(String texto) {
        System.out.println();
        System.out.println(Colores.BG_AZUL + Colores.BLANCO + Colores.NEGRITA +
                "  " + texto + "  " + Colores.RESET);
        separador();
    }

    // Imprime mensaje de error estándar. 
    public static void error(String mensaje) {
        System.out.println(Colores.BG_ROJO + Colores.BLANCO + Colores.NEGRITA + " ERROR " + Colores.RESET);
        System.out.println(Colores.BRIGHT_ROJO + "❌ " + mensaje + Colores.RESET);
    }

    //Imprime mensaje de exito estandar 
    public static void exito(String mensaje) {
        System.out.println(Colores.BG_VERDE + Colores.BLANCO + Colores.NEGRITA + " ✔ " + mensaje + " " + Colores.RESET);
    }
}
