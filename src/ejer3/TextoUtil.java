package ejer3;

public class TextoUtil {
    public static void main(String[] args){
        String[] nombres = {" uXÍa  lópez   ",
                "ANA", "", "    daNIEL     martiñán      "
        };
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i]);
            System.out.println(normalizarNombre(nombres[i]));

        }

        String[] codigos = {
                "BICI-0123",
                "BICI-123",
                "BICI-01234",
                "BICI-12A3",
                "bici-0123",
                "",
                null
        };
        for (int i = 0; i < codigos.length; i++) {
            System.out.println(codigos[i]);
            System.out.println(esCodigoValido(codigos[i]));
        }

        System.out.println("12.5;3.75;8.0");
        System.out.println(sumarKm("12.5;3.75;8.0"));

    }
    static String normalizarNombre(String nombre) {
        if (nombre.equals("")) {
            return "";
        }
        String[] palabras = nombre.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            String palabra = palabras[i];
            sb.append(palabra.substring(0,1).toUpperCase());
            sb.append(palabra.substring(1).toLowerCase());
            if(i < palabras.length - 1) {
                sb.append(' ');
            }
        }

        return sb.toString();
    }

    static boolean esCodigoValido(String codigo) {
        return codigo != null && codigo.matches("BICI-\\d{4}");
    }

    static double sumarKm(String linea){
        if(linea.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (String valor : linea.split(";")) {
            suma += Double.parseDouble(valor);
        }
        return suma;
    }

}
