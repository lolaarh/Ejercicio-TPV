import java.util.Scanner;

public class Ejercicio1{
    public static void main(String[] arg) {
    Scanner teclado = new Scanner(System. in);
    String nombrepeli = teclado.nexLine();
        System.out.println("¿Cuantas entrada
        System.out.println("¿Qué pelicula viene ts quiene?: ");
    int cantidadEntradas = teclado.nextInt();
    System. out .printIn(" ¿Cuantos años tiene?: ");
    int edad = teclado.nextInt();
    System. out printIn(" ¿Posee carnet de estudiante?: (true/false)");
    boolean tenerCarnet = teclado.nextBoolean();
    if (tenerCarnet = false) {
        String nocarnet = teclado.nextLine();
    }else {
        String sicarnet = teclado. nextLine();
        double subtotal = 8.50 * cantidadEntradas;
        System.out.println("Precio subtotal entradas:
                "+ subtotal);
        boolean menorde12 = teclado.nextBoolean();
        if (edad<12) {
            String menores12 = teclado.nextLine();
            double preciomenores12 = subtotal / 2;
            System.out.println("Precio final: " + preciomenores12);
        }
    }
    }
}