package Ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {
    public static final int EDAD_MAYORIA = 18; //Es una constante, no puede cambiar su valor

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Permite leer datos desde el teclado

        int edad;

        System.out.print("Intruduce tu edad: ");
        edad = scanner.nextInt(); // Guarda el numero introducido por el usuario.

        if (edad >= EDAD_MAYORIA) { // Compruba si tiene 18 o mas
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("No eres mayor de edad.");
        }

        scanner.close();
    }
}
