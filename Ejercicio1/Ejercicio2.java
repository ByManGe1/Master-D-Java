package Ejercicio1;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero;

        System.out.print("Introduce un numero entero: ");
        numero = scanner.nextInt();

        if (numero % 2 == 0)  { //Calcula el resto de dividir el numero 2
            System.out.println("El numero " + numero + " es PAR");
        }else {
            System.out.println("El numero " + numero + " es IMPAR");
        }
        scanner.close();
    }
}