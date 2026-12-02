package ejer1;

import java.util.Scanner;

public class ResumenViaje {
    public static final int MINUTOS_POR_HORA = 60;
    public static final double PRECIO_MINUTO = 0.12;
    public static final int BAJADA_BANDERA = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Minutos: ");
        int minutos = sc.nextInt();
        sc.nextLine();
        System.out.print("Kilometros: ");
        double kilometros = sc.nextDouble();
        sc.nextLine();

        //cálculos
        int horas = minutos / MINUTOS_POR_HORA;
        int minutosRestantes = minutos % MINUTOS_POR_HORA;
        double horasDecimales = (double) minutos / MINUTOS_POR_HORA;
        double velocidad = kilometros / horasDecimales;
        double importe = BAJADA_BANDERA + minutos * PRECIO_MINUTO;
        int puntosVerdes = (int) kilometros;

        //Información de salida
        System.out.println("--- Resumen del viaje ---");
        System.out.println("Usuario: " + nombre);
        System.out.println("Duracion: " + horas + "h " + minutosRestantes + "min");
        System.out.printf("Velocidad media: %.2f km/h %n", velocidad);
        System.out.printf("Importe: %.2f € %n", importe);
        System.out.println("Puntos verdes: " + puntosVerdes);

        sc.close();
    }
}
