import java.util.Scanner;

/**
 * CLASH OF JAVA
 * Autor: Mario Cabello
 * Módulo: Programación
 * Descripción: Version 1.0 del juego de estrategia Clash of Clans, adaptado a Java.
 */
public class Main {
    public static void main(String[] args) { // Eliminado el throws Exception innecesario
        Scanner sc = new Scanner(System.in);
        
        // Constantes arregladas y renombradas para mayor claridad
        final int MAX_NIVEL = 10;
        final int COSTE_BASE_AYUNTAMIENTO = 60000;
        final int COSTE_BASE_CANION = 60000;
        final int INCREMENTO_COSTE_NIVEL = 30000;
        final int CANTIDAD_RECOLECCION = 2500;
        final int COSTE_BATALLA = 10000;
        final int RECOMPENSA_BATALLA = 90000;
        final int PROBABILIDAD_BASE = 30;
        final int INCREMENTO_PROBABILIDAD = 5;

        // Eliminado el array innecesario, variables de recursos inicializadas directamente
        int oro = 90000;
        int elixir = 90000;
        
        // Declaración de variables (una por línea)
        int ayuntamiento = 1;
        int canion = 1;
        int opcion = 0;
        int opcionMejora = 0;
        int probabilidadGanar;
        int tirada;
        String entradaRecoleccion; // Sustituto de pulsador
        char continuar;

        // Arrays utiles para almacenar los costes de mejora de cada nivel
        // Los rellenamos con un bucle 'for' para cumplir el requisito de recorrerlos.
        int[] tablaCostesAyuntamiento = new int[MAX_NIVEL];
        int[] tablaCostesCanion = new int[MAX_NIVEL];
        for (int i = 0; i < MAX_NIVEL; i++) {
            tablaCostesAyuntamiento[i] = COSTE_BASE_AYUNTAMIENTO + (i * INCREMENTO_COSTE_NIVEL);
            tablaCostesCanion[i] = COSTE_BASE_CANION + (i * INCREMENTO_COSTE_NIVEL);
        }

        // Pantalla de bienvenida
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
            System.out.print("Elige una opción: ");

            opcion = Integer.parseInt(sc.nextLine()); // Usamos nextLine y parseInt para evitar problemas de buffer

            switch (opcion) {
                case 1:
                    System.out.println("\n--- TUS RECURSOS ---");
                    System.out.println("Oro: " + oro);
                    System.out.println("Elixir: " + elixir);
                    System.out.println("Pulsa INTRO para volver...");
                    sc.nextLine(); // Pausa para leer
                break;

                case 2:
                    System.out.println("\n--- TUS EDIFICIOS ---");
                    System.out.println("Ayuntamiento: Nivel " + ayuntamiento);
                    if (ayuntamiento < MAX_NIVEL) {
                        System.out.println("  -> Coste próxima mejora: " + tablaCostesAyuntamiento[ayuntamiento] + " de Oro");
                    }
                    
                    System.out.println("Cañón: Nivel " + canion);
                    if (canion < MAX_NIVEL) {
                        System.out.println("  -> Coste próxima mejora: " + tablaCostesCanion[canion] + " de Elixir");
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
                        System.out.print("Elige una opción: ");
                        opcionMejora = Integer.parseInt(sc.nextLine()); // Usamos nextLine y parseInt para evitar problemas de buffer

                        switch (opcionMejora) {
                            case 1:
                                if (ayuntamiento >= MAX_NIVEL) {
                                    System.out.println("¡Has llegado al nivel máximo!");
                                } else {
                                    // Obtenemos el coste consultando el array
                                    int costeActualAyu = tablaCostesAyuntamiento[ayuntamiento];
                                    
                                    if (costeActualAyu > oro){
                                        System.out.println("Cuesta " + costeActualAyu + " de Oro y solo tienes " + oro + ".");
                                    } else {
                                        do {
                                            System.out.println("Coste de mejora: " + costeActualAyu + " de Oro.");
                                            System.out.println("Saldo actual: " + oro + " de Oro.");
                                            System.out.println("¿Seguro que quieres continuar? (S/N)");
                                            // Con upperCase arreglamos que las minúsculas den error
                                            continuar = Character.toUpperCase(sc.next().charAt(0));
                                            sc.nextLine(); 

                                            if (continuar == 'S') {
                                                oro -= costeActualAyu;
                                                ayuntamiento++;
                                                System.out.println("¡Ayuntamiento mejorado al nivel " + ayuntamiento + "!");
                                                System.out.println("Oro restante: " + oro);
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
                                if (canion >= MAX_NIVEL) {
                                    System.out.println("¡Has llegado al nivel máximo!");
                                } else {
                                    // Calculamos el coste una sola vez y lo usamos para evaluar, mostrar y cobrar.
                                    int costeActualCanion = tablaCostesCanion[canion];
                                    
                                    if (costeActualCanion > elixir){
                                        System.out.println("Cuesta " + costeActualCanion + " de Elixir y solo tienes " + elixir + ".");
                                    } else {
                                        do {
                                            System.out.println("Coste de mejora: " + costeActualCanion + " de Elixir.");
                                            System.out.println("Saldo actual: " + elixir + " de Elixir.");
                                            System.out.println("¿Seguro que quieres continuar? (S/N)");
                                            continuar = Character.toUpperCase(sc.next().charAt(0));
                                            sc.nextLine();

                                            if (continuar == 'S') {
                                                elixir -= costeActualCanion; // Ahora cobramos exactamente lo que anunciamos
                                                canion++;
                                                System.out.println("¡Cañón mejorado al nivel " + canion + "!");
                                                System.out.println("Elixir restante: " + elixir);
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

                            default:
                                System.out.println("Esa opción no es válida, pruebe otra.");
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
                            // Actualizamos el saldo de oro y mostramos la información al usuario
                            oro += CANTIDAD_RECOLECCION;
                            System.out.println("+" + CANTIDAD_RECOLECCION + " de Oro");
                            System.out.println("Saldo actual: " + oro + " de Oro");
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
                            elixir += CANTIDAD_RECOLECCION;
                            System.out.println("+" + CANTIDAD_RECOLECCION + " de Elixir");
                            System.out.println("Saldo actual: " + elixir + " de Elixir");
                        } else {
                            System.out.println("Comando no reconocido. Pulsa INTRO o 1.");
                        }
                    } while (!entradaRecoleccion.equals("1"));
                break;

                case 6:
                    System.out.println("\n--------BATALLA--------");
                    if (elixir < COSTE_BATALLA) {
                            System.out.println("Necesitas " + COSTE_BATALLA + " de Elixir para luchar.");
                            System.out.println("Tienes " + elixir + " de Elixir.");
                            System.out.println("Pulsa INTRO para volver al Menu Principal...");
                            sc.nextLine();
                    } else {
                        do {
                            System.out.println("Pagar " + COSTE_BATALLA + " de Elixir para luchar.");
                            System.out.println("Tienes " + elixir + " de Elixir.");
                            System.out.println("¿Quieres continuar? (S/N)");
                            continuar = Character.toUpperCase(sc.next().charAt(0));
                            sc.nextLine();

                            if (continuar == 'S') {
                                elixir -= COSTE_BATALLA;
                                probabilidadGanar = PROBABILIDAD_BASE + (canion * INCREMENTO_PROBABILIDAD); 
                                
                                System.out.println("\nNivel de cañón: " + canion + ". Probabilidad de victoria: " + probabilidadGanar + "%");
                                System.out.println("Tirando dados... (Pulsa INTRO)");
                                sc.nextLine();
                                
                                // (Random * 100) + 1 genera valores del 1 al 100 exactos
                                tirada = (int)(Math.random() * 100) + 1;
                                System.out.println("Resultado de la tirada: " + tirada);
                                
                                if (tirada <= probabilidadGanar) {
                                    System.out.println("¡HAS GANADO!");
                                    System.out.println("Botín: +" + RECOMPENSA_BATALLA + " de Oro y Elixir");
                                    oro += RECOMPENSA_BATALLA;
                                    elixir += RECOMPENSA_BATALLA;
                                } else {
                                    System.out.println("Has perdido esta vez...");
                                }
                                
                                System.out.println("Saldos -> Oro: " + oro + " | Elixir: " + elixir);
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
                    // Resumen de la partida al salir.
                    System.out.println("\n--- RESUMEN DE LA PARTIDA ---");
                    System.out.println("Ayuntamiento Nivel " + ayuntamiento);
                    System.out.println("Cañón Nivel " + canion);
                    System.out.println("Oro acumulado: " + oro);
                    System.out.println("Elixir acumulado: " + elixir);
                    System.out.println("¡Has salido del juego. Gracias por jugar!");
                break;

                default: 
                    System.out.println("Esa opción no es válida, prueba otra...");
                break;
            }

        } while (opcion != 7);

        sc.close();
    }
}