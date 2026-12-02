package javareverse;

import java.util.Locale;

/**
 * Sin argumentos: ejecuta las tablas de los programas 5, 6 y 7.
 * Con dos argumentos: java -cp target/classes javareverse.App <p> <dof>  (búsqueda del programa 6).
 */
public class App {

    private static final double E = 0.0000001;

    public static void main(String[] args) {
        if (args.length == 0) {
            Logic logic = new Logic();
            System.out.println("== Programa 5: integral de 0 a x ==");
            logic.logic1a();
            System.out.println();
            System.out.println("== Programa 6: x para un p dado ==");
            logic.logic2a();
            System.out.println();
            System.out.println("== Programa 7: regresion, correlacion e intervalo de prediccion ==");
            logic.logic3a();
        } else if (args.length == 2) {
            try {
                double p = Double.parseDouble(args[0]);
                int dof = Integer.parseInt(args[1]);
                double x = new TSearch(p, dof, E).findX();
                System.out.println(String.format(Locale.US,
                        "p = %.5f, dof = %d  ->  x = %.5f", p, dof, x));
            } catch (NumberFormatException e) {
                System.out.println("p debe ser decimal con punto (ej. 0.45) y dof entero (ej. 15).");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Uso: java -cp target/classes javareverse.App [<p> <dof>]");
        }
    }
}
