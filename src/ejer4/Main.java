package ejer4;
import java.awt.*;
import java.time.LocalDate;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        // Operación 1: crea una flota llamada "flota" con capacidad para 3  bicicletas
        // e intenta añadir estas 4, mostrando el resultado de cada intento:
        // "Urbana" con última revisión el 10/03/2026, "Eléctrica" con última revisión
        // el 01/09/2026, una con modelo vacío y "Plegable" (no debe poder añadirse).
        Flota flota = new Flota(3);
        flota.anadir(new Bicicleta("Urbana"));
        flota.anadir(new Bicicleta("Eléctrica", LocalDate.of(2025,11,29)));
        flota.anadir(new Bicicleta(""));
        flota.anadir(new Bicicleta("plegable"));

        // Operación 2: muestra las bicicletas creadas (4) y el contenido de la flota.
        System.out.println("Bicicletas creadas: " +
                Bicicleta.getBicicletasCreadas());
        flota.mostrar();


        // Operación 3: busca B-002 e intenta alquilarla dos veces (true, false).
        Bicicleta b1 = flota.buscar("B-002");
        System.out.println("Alquilando B-002: " + b1.alquilar());
        System.out.println("Alquilando B-002: " + b1.alquilar());

        // Después intenta devolverla con -3 km (false) y con 12.5 km (true).
        System.out.println("Devolviendo B-002: " + b1.devolver(-3));
        System.out.println("Devolviendo B-002: " + b1.devolver(12.5));
        System.out.println("Devolviendo B-002: " + b1.devolver(12.5));

        // Operación 4: comprueba necesitaRevision con la fecha 07/11/2026
        // en B-002 (false) y en B-001 (true). Busca también B-999 (null).
        System.out.println("Necesita revisión: " + b1.necesitaRevision(LocalDate.of(2026,11,7)));

        // Operación 5: envía B-003 a reparación (true).
        Bicicleta b3 = flota.buscar("B-003");
        //System.out.println("B-003 a reparación: " + b3.enviarAReparacion());
        System.out.println(b3);

        // Operación 6: llama 3 veces a alquilarAleatoria con un mismo objeto Random.
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            Bicicleta alquilada = flota.alquilaAleatoria(random);
            if (alquilada != null) {
                System.out.println("Alquilada: " + alquilada.getCodigo());
            } else {
                System.out.println("No se ha podido alquilar");
            }
        }

        // Muestra el código de la bicicleta alquilada o, si devuelve null,
        // el mensaje "No se ha podido alquilar".
    }
}