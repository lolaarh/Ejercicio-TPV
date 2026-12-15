import java.util.Scanner;

public class CorreccionEjercicio2 {
    /*
        La cuota mensual no puede superar el 35% de los ingresos mensuales del solicitante.
        No se conceden préstamos a menores de 21 años ni a personas que tengan deudas activas impagadas
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca su nombre: ");
        String nombre = teclado.nextLine();
        System.out.println("Introduzca su edad :");
        double edad = teclado.nextInt();
        System.out.println("Introduzca sus ingresos mensuales: ");
        double ingresoMensual = teclado.nextInt();
        System.out.println("Introduzca la cantidad total del prestamo: ");
        double cantidadPrestamo = teclado.nextDouble();
        System.out.println("¿En cuantos meses desea devolverlo?: ");
        int meses = teclado.nextInt();


        boolean tieneDeuda = teclado.nextBoolean();

        /*
        Una forma de hacerlo
        System.out.println("¿Tienes deudas activas impagadas? (true/false)");
        boolean ausenciaDeuda = teclado.nextBoolean();
        ausenciaDeuda = !ausenciaDeuda;

         el ! lo ponemos para negarlo ya que para nosotros lo bueno es que tenga ausencia de deuda
         en plan si el usuario no tiene deuda dirá no (false) entonces nuestro programa regristrará que no
         hay ausencia de deuda (false ausenciDeuda), osea q registrará q si q debe dinero cuando el usuario no lo
         debe. Por eso lo negamos no no ausencia de deuda = si ausencia de deuda = no debe dinero (!ausenciaDeuda)
        */
        double cuotaMensual = cantidadPrestamo / meses;
        double limiteCouta = ingresoMensual * 0.35;

        /*
        ALTERNATIVA IF SIMPLES (1 CONDICION POR CADA IF)
        if (edad < 21){
            System.out.println("CRÉDITO DENEGADO");
        } else if (tieneDeudas) {
            System.out.println("CRÉDITO DENEGADO");
        } else {
            System.out.println("CREDITO AUTORIZADO);
        }
        */
        /*
        ALTERNATIVA IF COMPUESTA O MULTIPLE (+1 CONDICIÓN EN UN MISMO IF)
        if (edad >= 21 // tieneDeuda){
            System.out.println("CREDITO DENEGADO");
        }else{
            System.out.println("CREDITO AUTORIZADO");
        }
         */
        if(edad <= 21 && !tieneDeuda){
            if (cuotaMensual <= limiteCouta) {
                    System.out.println("CREDITO CONCEDIDO: \nCuota mensual de: " +  cuotaMensual + " resultante frente a la cuota máxima permitida => " + limiteCuota);
            }else{
                System.out.println("CREDITO DENEGADO por la cuota mensual exceder el 35% de los ingresos mensuales del solicitante.");
            }
        }else{
            System.out.println("CREDITO DENEGADO por alguna de estas razones:" +
                    "\nEdad inválida, eres demasiado joven (<21): " + edad +
                    "\nTienes deudas activas impagadas: " + tieneDeuda);
        }
    }
}