package Ejercicio1;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // Generar dos números entre 0 y 99
        int numero1 = random.nextInt(100);
        int numero2 = random.nextInt(100);

        System.out.println("Número 1: " + numero1);
        System.out.println("Número 2: " + numero2);

        // Preguntar operación
        System.out.println("\n¿Qué operación deseas realizar?");
        System.out.println("1 - Sumar");
        System.out.println("2 - Restar");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.println("5 - Obtener resto");

        System.out.print("Elige una opción (1-5): ");
        int opcion = scanner.nextInt();

        double resultadoCorrecto = 0;
        boolean operacionValida = true;

        switch (opcion) {
            case 1:
                resultadoCorrecto = numero1 + numero2;
                break;
            case 2:
                resultadoCorrecto = numero1 - numero2;
                break;
            case 3:
                resultadoCorrecto = numero1 * numero2;
                break;
            case 4:
                if (numero2 != 0) {
                    resultadoCorrecto = (double) numero1 / numero2;
                } else {
                    operacionValida = false;
                }
                break;
            case 5:
                if (numero2 != 0) {
                    resultadoCorrecto = numero1 % numero2;
                } else {
                    operacionValida = false;
                }
                break;
            default:
                operacionValida = false;
        }

        if (operacionValida) {

            System.out.print("Introduce el resultado de la operación: ");
            double respuestaUsuario = scanner.nextDouble();

            if (respuestaUsuario == resultadoCorrecto) {
                System.out.println("✅ Correcto. El resultado es: " + resultadoCorrecto);
            } else {
                System.out.println("❌ Incorrecto.");
                System.out.println("El resultado correcto era: " + resultadoCorrecto);
            }

        } else {
            System.out.println("ERROR – No se puede realizar la operación seleccionada.");
        }

        scanner.close();
    }
}
