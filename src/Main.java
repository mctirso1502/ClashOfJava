import java.util.Scanner;
import util.Colores;
import util.LectorConsola;

/**
 * CLASH OF JAVA
 * Autor: Mario Cabello
 * Módulo: Programación
 * Descripción: Version 2.1 modularizada, encapsulada y con utilidades de consola.
 */
public class Main {
    static final int MAX_NIVEL = 10;
    static final int COSTE_BASE_AYUNTAMIENTO = 60000;
    static final int COSTE_BASE_CANION = 60000;
    static final int INCREMENTO_COSTE_NIVEL = 30000;
    static final int CANTIDAD_RECOLECCION = 2500;
    static final int COSTE_BATALLA = 10000;
    static final int RECOMPENSA_BATALLA = 90000;
    static final int PROBABILIDAD_BASE = 30;
    static final int INCREMENTO_PROBABILIDAD = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aldea aldea = new Aldea(90000, 90000);

        int[] tablaCostesAyuntamiento = crearTablaCostes(COSTE_BASE_AYUNTAMIENTO);
        int[] tablaCostesCanion = crearTablaCostes(COSTE_BASE_CANION);

        mostrarBienvenida(sc);

        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = LectorConsola.pedirEntero(sc, "Elige una opción: ", 1, 7);

            switch (opcion) {
                case 1:
                    verRecursos(sc, aldea);
                    break;
                case 2:
                    verEdificios(sc, aldea, tablaCostesAyuntamiento, tablaCostesCanion);
                    break;
                case 3:
                    menuMejoras(sc, aldea, tablaCostesAyuntamiento, tablaCostesCanion);
                    break;
                case 4:
                    aldea.setOro(recolectarRecurso(sc, "Oro", Colores.AMARILLO, aldea.getOro()));
                    break;
                case 5:
                    aldea.setElixir(recolectarRecurso(sc, "Elixir", Colores.MORADO, aldea.getElixir()));
                    break;
                case 6:
                    jugarBatalla(sc, aldea);
                    break;
                case 7:
                    mostrarResumen(aldea);
                    break;
            }
        } while (opcion != 7);

        sc.close();
    }

    public static int[] crearTablaCostes(int costeBase) {
        int[] tabla = new int[MAX_NIVEL];
        for (int i = 0; i < MAX_NIVEL; i++) {
            tabla[i] = costeBase + (i * INCREMENTO_COSTE_NIVEL);
        }
        return tabla;
    }

    public static void mostrarBienvenida(Scanner sc) {
        System.out.println(Colores.CIAN + "\n¡BIENVENIDO A TU REINO!" + Colores.RESET);
        System.out.println("Construye tu imperio, recolecta recursos y gana batallas.");
        LectorConsola.pedirTexto(sc, "Pulsa INTRO para jugar...");
    }

    public static void mostrarMenuPrincipal() {
        System.out.println(Colores.CIAN + "\n--------MENU PRINCIPAL--------" + Colores.RESET);
        System.out.println("1. Ver recursos");
        System.out.println("2. Ver niveles y próximos costes");
        System.out.println("3. Mejoras");
        System.out.println("4. Recolectar " + Colores.AMARILLO + "Oro" + Colores.RESET);
        System.out.println("5. Recolectar " + Colores.MORADO + "Elixir" + Colores.RESET);
        System.out.println("6. " + Colores.ROJO + "Batalla" + Colores.RESET);
        System.out.println("7. Salir");
    }

    public static boolean pedirConfirmacion(Scanner sc) {
        String respuesta;
        do {
            respuesta = LectorConsola.pedirTexto(sc, "¿Seguro que quieres continuar? (S/N): ").trim().toUpperCase();
            if (!respuesta.equals("S") && !respuesta.equals("N")) {
                System.out.println(Colores.ROJO + "Opción no válida. Escribe S o N." + Colores.RESET);
            }
        } while (!respuesta.equals("S") && !respuesta.equals("N"));

        return respuesta.equals("S");
    }

    public static void verRecursos(Scanner sc, Aldea aldea) {
        System.out.println(Colores.CIAN + "\n--- TUS RECURSOS ---" + Colores.RESET);
        System.out.println(Colores.AMARILLO + "Oro: " + aldea.getOro() + Colores.RESET);
        System.out.println(Colores.MORADO + "Elixir: " + aldea.getElixir() + Colores.RESET);
        LectorConsola.pedirTexto(sc, "Pulsa INTRO para volver...");
    }

    public static void verEdificios(Scanner sc, Aldea aldea, int[] costesAyu, int[] costesCanion) {
        System.out.println(Colores.CIAN + "\n--- TUS EDIFICIOS ---" + Colores.RESET);
        System.out.println("Ayuntamiento: Nivel " + aldea.getAyuntamiento());
        if (aldea.getAyuntamiento() < MAX_NIVEL) {
            System.out.println("  -> Coste próxima mejora: " + Colores.AMARILLO + costesAyu[aldea.getAyuntamiento()] + " de Oro" + Colores.RESET);
        }

        System.out.println("Cañón: Nivel " + aldea.getCanion());
        if (aldea.getCanion() < MAX_NIVEL) {
            System.out.println("  -> Coste próxima mejora: " + Colores.MORADO + costesCanion[aldea.getCanion()] + " de Elixir" + Colores.RESET);
        }
        LectorConsola.pedirTexto(sc, "Pulsa INTRO para volver...");
    }

    public static void menuMejoras(Scanner sc, Aldea aldea, int[] costesAyu, int[] costesCanion) {
        int opcionMejora;
        do {
            System.out.println(Colores.CIAN + "\n----MENU MEJORAS----" + Colores.RESET);
            System.out.println("1. Mejorar Ayuntamiento");
            System.out.println("2. Mejorar Cañón");
            System.out.println("3. Volver al Menu Principal");
            opcionMejora = LectorConsola.pedirEntero(sc, "Elige una opción: ", 1, 3);

            switch (opcionMejora) {
                case 1:
                    mejorarAyuntamiento(sc, aldea, costesAyu);
                    break;
                case 2:
                    mejorarCanion(sc, aldea, costesCanion);
                    break;
                case 3:
                    System.out.println("Volviendo al Menú Principal...");
                    break;
            }
        } while (opcionMejora != 3);
    }

    public static void mejorarAyuntamiento(Scanner sc, Aldea aldea, int[] costesAyu) {
        if (aldea.getAyuntamiento() >= MAX_NIVEL) {
            System.out.println(Colores.VERDE + "¡Has llegado al nivel máximo!" + Colores.RESET);
            return;
        }

        int coste = costesAyu[aldea.getAyuntamiento()];
        if (coste > aldea.getOro()) {
            System.out.println(Colores.ROJO + "Cuesta " + coste + " de Oro y solo tienes " + aldea.getOro() + "." + Colores.RESET);
            return;
        }

        System.out.println("Coste de mejora: " + Colores.AMARILLO + coste + " de Oro." + Colores.RESET);
        System.out.println("Saldo actual: " + Colores.AMARILLO + aldea.getOro() + " de Oro." + Colores.RESET);

        if (pedirConfirmacion(sc)) {
            aldea.setOro(aldea.getOro() - coste);
            aldea.setAyuntamiento(aldea.getAyuntamiento() + 1);
            System.out.println(Colores.VERDE + "¡Ayuntamiento mejorado al nivel " + aldea.getAyuntamiento() + "!" + Colores.RESET);
            System.out.println("Oro restante: " + Colores.AMARILLO + aldea.getOro() + Colores.RESET);
        } else {
            System.out.println(Colores.ROJO + "Operación cancelada." + Colores.RESET);
        }
    }

    public static void mejorarCanion(Scanner sc, Aldea aldea, int[] costesCanion) {
        if (aldea.getCanion() >= MAX_NIVEL) {
            System.out.println(Colores.VERDE + "¡Has llegado al nivel máximo!" + Colores.RESET);
            return;
        }

        int coste = costesCanion[aldea.getCanion()];
        if (coste > aldea.getElixir()) {
            System.out.println(Colores.ROJO + "Cuesta " + coste + " de Elixir y solo tienes " + aldea.getElixir() + "." + Colores.RESET);
            return;
        }

        System.out.println("Coste de mejora: " + Colores.MORADO + coste + " de Elixir." + Colores.RESET);
        System.out.println("Saldo actual: " + Colores.MORADO + aldea.getElixir() + " de Elixir." + Colores.RESET);

        if (pedirConfirmacion(sc)) {
            aldea.setElixir(aldea.getElixir() - coste);
            aldea.setCanion(aldea.getCanion() + 1);
            System.out.println(Colores.VERDE + "¡Cañón mejorado al nivel " + aldea.getCanion() + "!" + Colores.RESET);
            System.out.println("Elixir restante: " + Colores.MORADO + aldea.getElixir() + Colores.RESET);
        } else {
            System.out.println(Colores.ROJO + "Operación cancelada." + Colores.RESET);
        }
    }

    public static int recolectarRecurso(Scanner sc, String nombreRecurso, String color, int saldoActual) {
        System.out.println(color + "\n--- RECOLECCIÓN DE " + nombreRecurso.toUpperCase() + " ---" + Colores.RESET);
        System.out.println("Pulsa INTRO para recolectar " + nombreRecurso);
        System.out.println("Escribe 1 para salir al Menu Principal");

        String entrada;
        do {
            entrada = LectorConsola.pedirTexto(sc, "");
            if (entrada.equals("1")) {
                System.out.println("Saliendo al Menú Principal...");
            } else if (entrada.isEmpty()) {
                saldoActual += CANTIDAD_RECOLECCION;
                System.out.println(Colores.VERDE + "+" + CANTIDAD_RECOLECCION + " de " + nombreRecurso + Colores.RESET);
                System.out.println("Saldo actual: " + color + saldoActual + " de " + nombreRecurso + Colores.RESET);
            } else {
                System.out.println(Colores.ROJO + "Comando no reconocido. Pulsa INTRO o 1." + Colores.RESET);
            }
        } while (!entrada.equals("1"));

        return saldoActual;
    }

    public static void jugarBatalla(Scanner sc, Aldea aldea) {
        System.out.println(Colores.ROJO + "\n--------BATALLA--------" + Colores.RESET);
        if (aldea.getElixir() < COSTE_BATALLA) {
            System.out.println(Colores.ROJO + "Necesitas " + COSTE_BATALLA + " de Elixir para luchar." + Colores.RESET);
            System.out.println("Tienes " + Colores.MORADO + aldea.getElixir() + " de Elixir." + Colores.RESET);
            LectorConsola.pedirTexto(sc, "Pulsa INTRO para volver al Menu Principal...");
            return;
        }

        System.out.println("Pagar " + Colores.MORADO + COSTE_BATALLA + " de Elixir" + Colores.RESET + " para luchar.");
        System.out.println("Tienes " + Colores.MORADO + aldea.getElixir() + " de Elixir." + Colores.RESET);

        if (pedirConfirmacion(sc)) {
            aldea.setElixir(aldea.getElixir() - COSTE_BATALLA);
            int probabilidadGanar = PROBABILIDAD_BASE + (aldea.getCanion() * INCREMENTO_PROBABILIDAD);

            System.out.println("\nNivel de cañón: " + aldea.getCanion() + ". Probabilidad de victoria: " + Colores.AZUL + probabilidadGanar + "%" + Colores.RESET);
            LectorConsola.pedirTexto(sc, "Tirando dados... (Pulsa INTRO)");

            int tirada = (int) (Math.random() * 100) + 1;
            System.out.println("Resultado de la tirada: " + tirada);

            if (tirada <= probabilidadGanar) {
                System.out.println(Colores.VERDE + "¡HAS GANADO!" + Colores.RESET);
                System.out.println("Botín: " + Colores.VERDE + "+" + RECOMPENSA_BATALLA + " de Oro y Elixir" + Colores.RESET);
                aldea.setOro(aldea.getOro() + RECOMPENSA_BATALLA);
                aldea.setElixir(aldea.getElixir() + RECOMPENSA_BATALLA);
            } else {
                System.out.println(Colores.ROJO + "Has perdido esta vez..." + Colores.RESET);
            }

            System.out.println("Saldos -> " + Colores.AMARILLO + "Oro: " + aldea.getOro() + Colores.RESET + " | " + Colores.MORADO + "Elixir: " + aldea.getElixir() + Colores.RESET);
            LectorConsola.pedirTexto(sc, "Pulsa INTRO para volver al Menu Principal...");
        } else {
            System.out.println(Colores.AMARILLO + "Retirada a tiempo..." + Colores.RESET);
        }
    }

    public static void mostrarResumen(Aldea aldea) {
        System.out.println(Colores.CIAN + "\n--- RESUMEN DE LA PARTIDA ---" + Colores.RESET);
        System.out.println("Ayuntamiento Nivel " + aldea.getAyuntamiento());
        System.out.println("Cañón Nivel " + aldea.getCanion());
        System.out.println(Colores.AMARILLO + "Oro acumulado: " + aldea.getOro() + Colores.RESET);
        System.out.println(Colores.MORADO + "Elixir acumulado: " + aldea.getElixir() + Colores.RESET);
        System.out.println(Colores.VERDE + "¡Has salido del juego. Gracias por jugar!" + Colores.RESET);
    }
}