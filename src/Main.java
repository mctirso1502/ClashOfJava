import java.util.Scanner;
import util.LectorConsola;

/**
 * CLASH OF JAVA
 * Autor: Mario Cabello
 * Módulo: Programación
 * Descripción: Version 1.2 con clase Aldea encapsulada.
 */
public class Main {
    static final int MAX_NIVEL = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int COSTE_BASE_AYUNTAMIENTO = 60000;
        final int COSTE_BASE_CANION = 60000;
        final int INCREMENTO_COSTE_NIVEL = 30000;
        final int CANTIDAD_RECOLECCION = 2500;
        final int COSTE_BATALLA = 10000;
        final int RECOMPENSA_BATALLA = 90000;
        final int PROBABILIDAD_BASE = 30;
        final int INCREMENTO_PROBABILIDAD = 5;

        Aldea aldea = new Aldea(90000, 90000);

        int opcion = 0;
        int opcionMejora = 0;
        int probabilidadGanar;
        int tirada;
        String entradaRecoleccion;
        char continuar;

        int[] tablaCostesAyuntamiento = new int[MAX_NIVEL];
        int[] tablaCostesCanion = new int[MAX_NIVEL];
        for (int i = 0; i < MAX_NIVEL; i++) {
            tablaCostesAyuntamiento[i] = COSTE_BASE_AYUNTAMIENTO + (i * INCREMENTO_COSTE_NIVEL);
            tablaCostesCanion[i] = COSTE_BASE_CANION + (i * INCREMENTO_COSTE_NIVEL);
        }

        System.out.println("\n¡BIENVENIDO A TU REINO!");
        System.out.println("Construye tu imperio, recolecta recursos y gana batallas.");
        System.out.println("Pulsa INTRO para jugar...");
        sc.nextLine();

        do {
            System.out.println("\n--------MENU PRINCIPAL--------");
            System.out.println("1. Ver recursos");
            System.out.println("2. Ver niveles y próximos costes");
            System.out.println("3. Mejoras");
            System.out.println("4. Recolectar Oro");
            System.out.println("5. Recolectar Elixir");
            System.out.println("6. Batalla");
            System.out.println("7. Salir");

            opcion = LectorConsola.pedirEntero(sc, "Elige una opción: ", 1, 7);

            switch (opcion) {
                case 1:
                    System.out.println("\n--- TUS RECURSOS ---");
                    System.out.println("Oro: " + aldea.getOro());
                    System.out.println("Elixir: " + aldea.getElixir());
                    System.out.println("Pulsa INTRO para volver...");
                    sc.nextLine();
                    break;

                case 2:
                    System.out.println("\n--- TUS EDIFICIOS ---");
                    System.out.println("Ayuntamiento: Nivel " + aldea.getAyuntamiento());
                    if (aldea.getAyuntamiento() < MAX_NIVEL) {
                        System.out.println("  -> Coste próxima mejora: " + tablaCostesAyuntamiento[aldea.getAyuntamiento()] + " de Oro");
                    }

                    System.out.println("Cañón: Nivel " + aldea.getCanion());
                    if (aldea.getCanion() < MAX_NIVEL) {
                        System.out.println("  -> Coste próxima mejora: " + tablaCostesCanion[aldea.getCanion()] + " de Elixir");
                    }
                    System.out.println("Pulsa INTRO para volver...");
                    sc.nextLine();
                    break;

                case 3:
                    do {
                        System.out.println("\n----MENU MEJORAS----");
                        System.out.println("1. Mejorar Ayuntamiento");
                        System.out.println("2. Mejorar Cañón");
                        System.out.println("3. Volver al Menu Principal");
                        opcionMejora = LectorConsola.pedirEntero(sc, "Elige una opción: ", 1, 3);

                        switch (opcionMejora) {
                            case 1:
                                if (aldea.getAyuntamiento() >= MAX_NIVEL) {
                                    System.out.println("¡Has llegado al nivel máximo!");
                                } else {
                                    int costeActualAyu = tablaCostesAyuntamiento[aldea.getAyuntamiento()];
                                    if (costeActualAyu > aldea.getOro()) {
                                        System.out.println("Cuesta " + costeActualAyu + " de Oro y solo tienes " + aldea.getOro() + ".");
                                    } else {
                                        do {
                                            System.out.println("Coste de mejora: " + costeActualAyu + " de Oro.");
                                            System.out.println("Saldo actual: " + aldea.getOro() + " de Oro.");
                                            System.out.println("¿Seguro que quieres continuar? (S/N)");
                                            continuar = Character.toUpperCase(sc.next().charAt(0));
                                            sc.nextLine();

                                            if (continuar == 'S') {
                                                aldea.setOro(aldea.getOro() - costeActualAyu);
                                                aldea.setAyuntamiento(aldea.getAyuntamiento() + 1);
                                                System.out.println("¡Ayuntamiento mejorado al nivel " + aldea.getAyuntamiento() + "!");
                                                System.out.println("Oro restante: " + aldea.getOro());
                                            } else if (continuar == 'N') {
                                                System.out.println("Operación cancelada.");
                                            } else {
                                                System.out.println("Opción no válida. Escribe S o N.");
                                            }
                                        } while (continuar != 'S' && continuar != 'N');
                                    }
                                }
                                break;

                            case 2:
                                if (aldea.getCanion() >= MAX_NIVEL) {
                                    System.out.println("¡Has llegado al nivel máximo!");
                                } else {
                                    int costeActualCanion = tablaCostesCanion[aldea.getCanion()];
                                    if (costeActualCanion > aldea.getElixir()) {
                                        System.out.println("Cuesta " + costeActualCanion + " de Elixir y solo tienes " + aldea.getElixir() + ".");
                                    } else {
                                        do {
                                            System.out.println("Coste de mejora: " + costeActualCanion + " de Elixir.");
                                            System.out.println("Saldo actual: " + aldea.getElixir() + " de Elixir.");
                                            System.out.println("¿Seguro que quieres continuar? (S/N)");
                                            continuar = Character.toUpperCase(sc.next().charAt(0));
                                            sc.nextLine();

                                            if (continuar == 'S') {
                                                aldea.setElixir(aldea.getElixir() - costeActualCanion);
                                                aldea.setCanion(aldea.getCanion() + 1);
                                                System.out.println("¡Cañón mejorado al nivel " + aldea.getCanion() + "!");
                                                System.out.println("Elixir restante: " + aldea.getElixir());
                                            } else if (continuar == 'N') {
                                                System.out.println("Operación cancelada.");
                                            } else {
                                                System.out.println("Opción no válida. Escribe S o N.");
                                            }
                                        } while (continuar != 'S' && continuar != 'N');
                                    }
                                }
                                break;

                            case 3:
                                System.out.println("Volviendo al Menú Principal...");
                                break;
                        }
                    } while (opcionMejora != 3);
                    break;

                case 4:
                    System.out.println("\n--- RECOLECCIÓN DE ORO ---");
                    System.out.println("Pulsa INTRO para recolectar Oro");
                    System.out.println("Escribe 1 para salir al Menu Principal");
                    do {
                        entradaRecoleccion = sc.nextLine();
                        if (entradaRecoleccion.equals("1")) {
                            System.out.println("Saliendo al Menú Principal...");
                        } else if (entradaRecoleccion.isEmpty()) {
                            aldea.setOro(aldea.getOro() + CANTIDAD_RECOLECCION);
                            System.out.println("+" + CANTIDAD_RECOLECCION + " de Oro");
                            System.out.println("Saldo actual: " + aldea.getOro() + " de Oro");
                        } else {
                            System.out.println("Comando no reconocido. Pulsa INTRO o 1.");
                        }
                    } while (!entradaRecoleccion.equals("1"));
                    break;

                case 5:
                    System.out.println("\n--- RECOLECCIÓN DE ELIXIR ---");
                    System.out.println("Pulsa INTRO para recolectar Elixir");
                    System.out.println("Escribe 1 para salir al Menu Principal");
                    do {
                        entradaRecoleccion = sc.nextLine();
                        if (entradaRecoleccion.equals("1")) {
                            System.out.println("Saliendo al Menú Principal...");
                        } else if (entradaRecoleccion.isEmpty()) {
                            aldea.setElixir(aldea.getElixir() + CANTIDAD_RECOLECCION);
                            System.out.println("+" + CANTIDAD_RECOLECCION + " de Elixir");
                            System.out.println("Saldo actual: " + aldea.getElixir() + " de Elixir");
                        } else {
                            System.out.println("Comando no reconocido. Pulsa INTRO o 1.");
                        }
                    } while (!entradaRecoleccion.equals("1"));
                    break;

                case 6:
                    System.out.println("\n--------BATALLA--------");
                    if (aldea.getElixir() < COSTE_BATALLA) {
                        System.out.println("Necesitas " + COSTE_BATALLA + " de Elixir para luchar.");
                        System.out.println("Tienes " + aldea.getElixir() + " de Elixir.");
                        System.out.println("Pulsa INTRO para volver al Menu Principal...");
                        sc.nextLine();
                    } else {
                        do {
                            System.out.println("Pagar " + COSTE_BATALLA + " de Elixir para luchar.");
                            System.out.println("Tienes " + aldea.getElixir() + " de Elixir.");
                            System.out.println("¿Quieres continuar? (S/N)");
                            continuar = Character.toUpperCase(sc.next().charAt(0));
                            sc.nextLine();

                            if (continuar == 'S') {
                                aldea.setElixir(aldea.getElixir() - COSTE_BATALLA);
                                probabilidadGanar = PROBABILIDAD_BASE + (aldea.getCanion() * INCREMENTO_PROBABILIDAD);

                                System.out.println("\nNivel de cañón: " + aldea.getCanion() + ". Probabilidad de victoria: " + probabilidadGanar + "%");
                                System.out.println("Tirando dados... (Pulsa INTRO)");
                                sc.nextLine();

                                tirada = (int) (Math.random() * 100) + 1;
                                System.out.println("Resultado de la tirada: " + tirada);

                                if (tirada <= probabilidadGanar) {
                                    System.out.println("¡HAS GANADO!");
                                    System.out.println("Botín: +" + RECOMPENSA_BATALLA + " de Oro y Elixir");
                                    aldea.setOro(aldea.getOro() + RECOMPENSA_BATALLA);
                                    aldea.setElixir(aldea.getElixir() + RECOMPENSA_BATALLA);
                                } else {
                                    System.out.println("Has perdido esta vez...");
                                }

                                System.out.println("Saldos -> Oro: " + aldea.getOro() + " | Elixir: " + aldea.getElixir());
                                System.out.println("Pulsa INTRO para volver al Menu Principal...");
                                sc.nextLine();
                            } else if (continuar == 'N') {
                                System.out.println("Retirada a tiempo...");
                            } else {
                                System.out.println("Esa opción no es válida, escribe S o N.");
                            }
                        } while (continuar != 'S' && continuar != 'N');
                    }
                    break;

                case 7:
                    System.out.println("\n--- RESUMEN DE LA PARTIDA ---");
                    System.out.println("Ayuntamiento Nivel " + aldea.getAyuntamiento());
                    System.out.println("Cañón Nivel " + aldea.getCanion());
                    System.out.println("Oro acumulado: " + aldea.getOro());
                    System.out.println("Elixir acumulado: " + aldea.getElixir());
                    System.out.println("¡Has salido del juego. Gracias por jugar!");
                    break;
            }

        } while (opcion != 7);

        sc.close();
    }
}