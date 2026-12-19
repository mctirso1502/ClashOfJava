package util;
import java.time.LocalDate;
import java.util.Scanner;

public class LectorConsola {
    public static String pedirTexto (Scanner teclado, String mensaje) {
        System.out.print(mensaje);
        String cadena = teclado.nextLine();
        return cadena;
    }
    
    public static int pedirEntero (Scanner teclado, String mensaje, int min, int max){
        boolean valido;
        int valor = 0;

        do { 
            valido = false;
            System.out.print(mensaje);

            if(teclado.hasNextInt()) {
                valor = Integer.parseInt(teclado.nextLine());
                if (valor >= min && valor <= max){
                    valido = true;
                }
                else {
                    System.out.println("El numero debe estar comprendido entre "+min+" y "+max);
                }
            }
            else {
                teclado.nextLine();
                System.out.println("Escriba un numero valido comprendido entre "+min+" y "+max);
            }
        } while (!valido);
        return valor;
    }

    public static double pedirDecimal (Scanner teclado, String mensaje, double min, double max){
        boolean valido;
        double valor = 0;

        do { 
            valido = false;
            System.out.print(mensaje);

            if(teclado.hasNextInt()) {
                valor = Double.parseDouble(teclado.nextLine());
                if (valor >= min && valor <= max){
                    valido = true;
                }
                else {
                    System.out.println("El numero debe estar comprendido entre "+min+" y "+max);
                }
            }
            else {
                teclado.nextLine();
                System.out.println("Escriba un numero valido comprendido entre "+min+" y "+max);
            }
        } while (!valido);
        return valor;
    }

    public static LocalDate pedirFecha (Scanner teclado, String mensaje) {
        System.out.println(mensaje);
        
        int anio = pedirEntero(teclado, "Año: ", 1900, LocalDate.now().getYear());
        int mes = pedirEntero(teclado, "Mes: ", 1, 12);
        int dia = pedirEntero(teclado, "Día: ", 1, 31);
        return LocalDate.of (anio, mes, dia);
    }
}
