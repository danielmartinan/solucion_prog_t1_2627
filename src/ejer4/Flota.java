package ejer4;

import java.util.Random;

public class Flota {
    private final Bicicleta[] bicicletas;
    private int numBicicletas;

    public Flota(int capacidad) {
        bicicletas = new Bicicleta[capacidad];
        numBicicletas = 0;
    }

    public boolean anadir(Bicicleta bici) {
        if (bici == null || numBicicletas == bicicletas.length) {
            return false;
        }
        bicicletas[numBicicletas] = bici;
        numBicicletas++;
        return true;
    }

    public Bicicleta buscar(String codigo) {
        for (int i = 0; i < bicicletas.length; i++) {
            if(bicicletas[i].getCodigo().equals(codigo)) {
                return bicicletas[i];
            }
        }
        return null;
    }

    public void mostrar() {
        for (int i = 0; i < bicicletas.length; i++) {
            System.out.println(bicicletas[i].toString());
        }
    }

    public Bicicleta alquilaAleatoria(Random r) {
        if (numBicicletas == 0) {
            return null;
        }
        Bicicleta biciAlAzar = bicicletas[r.nextInt(numBicicletas)];
        if(biciAlAzar.alquilar()){
            return biciAlAzar;
        }
        return null;
    }
}
