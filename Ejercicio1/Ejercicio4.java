package Ejercicio1;
import java.util.Random;

public class Ejercicio4 {
    public static void main(String[] args) {
        Random random = new Random();

        int numero1 = random.nextInt(11);
        int numero2 = random.nextInt(11);

        System.out.println("Numero 1: " + numero1);
        System.out.println("Numero 2: " + numero2);

        String resultado = (numero2 != 0)
                ? "Resultado de la division: " + ((double) numero1 / numero2)
                : "ERROR - No se puede dividir entre cero.";
        System.out.println(resultado);
    }
}
