package ejer2;

public class CodigoControl {
    public static void main(String[] args) {
        System.out.println("Suma de cifras de 12345: " + sumaCifras(12345));
        System.out.println("Digito de control de 12345: " + digitoControl(12345));

        int[] numeros = {0, 7, 19, 98765};

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Suma de cifras de " + numeros[i] + ": " + sumaCifras(numeros[i]));
            System.out.println("Dígito de control de " + numeros[i] + ": " + digitoControl(numeros[i]));
        }

    }

    static int sumaCifras(int n){
        //caso base
        if(n < 10) {
            return n;
        }
        //llamada recursiva
        return n % 10 + sumaCifras(n / 10);
    }

    static int digitoControl(int n) {
        //caso base
        if (n < 10) {
            return n;
        }
        return digitoControl(sumaCifras(n));
    }
}
