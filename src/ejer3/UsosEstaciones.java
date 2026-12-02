package ejer3;
public class UsosEstaciones {
    public static void main(String[] args) {
        String[] estaciones = {"Porto", "Praia", "Centro", "Instituto"};
        String[] dias = {"L", "M", "X", "J", "V"};
        int[][] usos = {
                {12, 8, 15, 10, 20},
                {5, 9, 3, 14, 2},
                {18, 22, 17, 25, 30},
                {7, 7, 11, 6, 4}
        };
        mostrarUsos(estaciones, dias, usos);
        System.out.print("Totales por estación:");
        for (int total : totalesPorEstacion(usos)) {
            System.out.print(" " + total);
        }
        System.out.println();
        System.out.println("Día con más usos: " + dias[diaConMasUsos(usos)]);
    }
    static void mostrarUsos(String[] estaciones, String[] dias, int[][] usos) {
        System.out.printf("%-10s", "Estación");
        for (String dia : dias) {
            System.out.printf("%4s", dia);
        }
        System.out.println();
        for (int f = 0; f < usos.length; f++) {
            System.out.printf("%-10s", estaciones[f]);
            for (int c = 0; c < usos[f].length; c++) {
                System.out.printf("%4d", usos[f][c]);
            }
            System.out.println();
        }
    }
    static int[] totalesPorEstacion(int[][] usos) {
        int[] totales = new int[usos.length];
        for (int fila = 0; fila < usos.length; fila++) {
            int suma = 0;
            for (int col = 0; col < usos[fila].length; col++) {
                suma += usos[fila][col];
            }
            totales[fila] = suma;
        }

        return totales;
    }
    static int diaConMasUsos(int[][] usos) {
        int indiceMax = 0;
        int sumaMax = 0;
        for (int col = 0; col < usos[0].length; col++) {
            int suma = 0;
            for (int fila = 0; fila < usos.length; fila++) {
                suma += usos[fila][col];
            }
            if(col == 0 || suma > sumaMax) {
                sumaMax = suma;
                indiceMax = col;
            }
        }
        return indiceMax;
    }
}