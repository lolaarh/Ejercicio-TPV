import java.util.Scanner;

public class CorreccionEjercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double precioEntrada = 8.5;

        System.out.println("¿Qué pelicula desea ver?");
        String pelicula = teclado.nextLine();
        System.out.println("¿Cuántas entradas desea comprar?");
        int cantidadEntradas = teclado.nextInt();
        System.out.println("¿Cuántos años tienes?");
        int edad = teclado.nextInt();
        System.out.println("¿Tienes carnet de estudiante? (true/false()");
        boolean tieneCarnetEstudiante = teclado.nextBoolean();

        double subTotal = cantidadEntradas * precioEntrada;
        double descuento = 0;

        if (edad < 12) {
            descuento = subTotal * 0.5;
        } else if (edad <= 25 && tieneCarnetEstudiante){
            //edad>=12 sobra en el parentesis pq ya se sobreentiende pq la condicion anterior
            descuento = subTotal * 0.2;
        } else {
            descuento = subTotal;
        }

        System.out.println("Aquí tiene su ticket :");
        System.out.println("Película: " + pelicula +
                        "\nCantidad de entradas: " + cantidadEntradas +
                        "\nSubtotal: " + subTotal +
                        "\nDescuento: " + descuento +
                        "\nTotal a pagar: " + (subTotal - descuento));

    }
}
