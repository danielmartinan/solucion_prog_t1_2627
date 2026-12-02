package ejer2;

import java.util.Scanner;

public class ControlBateria {

    public static final int KM_PRIMER_TRAMO = 10;
    public static final int CONSUMO_PRIMER_TRAMO = 2;
    public static final int CONSUMO_SEGUNDO_TRAMO = 3;

    public static void main(String[] args){
        final int SALIR = 0;
        final int VER_ESTADO = 2;
        final int REALIZAR_TRAYECTO = 1;

        int bateria = 100;
        int trayectos = 0;
        int kmAcumulados = 0;

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println(REALIZAR_TRAYECTO + ". Realizar trayecto");
            System.out.println(VER_ESTADO +". Ver estado");
            System.out.println(SALIR + ". Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case REALIZAR_TRAYECTO:
                    int kmTrayecto = leerEnteroPositivo(sc, "Kilometros:");
                    int consumo = calcularConsumo(kmTrayecto);
                    if(hayBateriaSuficiente(bateria, consumo)) {
                        bateria -= consumo;
                        trayectos++;
                        kmAcumulados += kmTrayecto;
                        System.out.println("Trayecto realizado. Consumo: " + consumo + " %");
                    } else {
                        System.out.println("Bateria insuficiente. Consumo necesario: " + consumo + " %");
                    }
                    break;
                case VER_ESTADO:
                    mostrarEstado(bateria, trayectos, kmAcumulados);
                    break;

                case SALIR:
                    System.out.println("Fin del programa.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != SALIR);
    }

    static int leerEnteroPositivo(Scanner scanner, String mensaje) {
        System.out.println(mensaje);
        int valor = scanner.nextInt();
        while (valor <= 0) {
            System.out.println("El valor debe ser mayor a 0");
            System.out.println(mensaje);
            valor = scanner.nextInt();
        }
        return valor;
    }

    static int calcularConsumo(int km) {
        int kmPrimerTramo = Math.min(km, KM_PRIMER_TRAMO);
        int kmSegundoTramo = Math.max(km - KM_PRIMER_TRAMO, 0);

        return kmPrimerTramo * CONSUMO_PRIMER_TRAMO + kmSegundoTramo * CONSUMO_SEGUNDO_TRAMO;
    }

    static boolean hayBateriaSuficiente(int bateria, int consumo) {
        return bateria >= consumo;
    }

    static String nivelBateria(int bateria) {
        if (bateria >= 60) {
            return "ALTO";
        } else if (bateria >= 20) {
            return "MEDIO";
        } else {
            return "BAJO";
        }
    }

    static void mostrarEstado(int bateria, int numTrayectos, int kilometros) {
        System.out.println("Bateria: " + bateria + " % (" + nivelBateria(bateria) + ")");
        System.out.println("Trayectos: " + numTrayectos);
        System.out.println("Kilometros: " + kilometros);
    }

}
