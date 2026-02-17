package Ejercicio1;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeroDia;

        System.out.print("Intruduce el numero del dia de la semana (1-7): ");
        numeroDia = scanner.nextInt();

        if (numeroDia == 1) {
            System.out.println("Lunes");
        } else if (numeroDia == 2) {
            System.out.println("Martes");
        }else if (numeroDia == 3) {
            System.out.println("Miercoles");
        }else if (numeroDia == 4) {
            System.out.println("Jueves");
        }else if (numeroDia == 5) {
            System.out.println("Viernes");
        }else if (numeroDia == 6) {
            System.out.println("Sabado");
        }else if (numeroDia == 7) {
            System.out.println("Domingo");
        }else {
            System.out.println("ERROR - El numero introducido no es un dia de la semana");
        }
        scanner.close();
    }
}
