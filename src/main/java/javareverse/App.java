package javareverse;

import java.util.Locale;

/**
 * Uso:
 *   java -jar target/program-7a-1.0-SNAPSHOT.jar                 todas las tablas (programas 5, 6 y 7)
 *   java -jar target/program-7a-1.0-SNAPSHOT.jar --test N        solo el test N (1 a 4) del programa 7
 *   java -jar target/program-7a-1.0-SNAPSHOT.jar <p> <dof>       búsqueda de x del programa 6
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
        } else if (args.length == 2 && args[0].equals("--test")) {
            runSingleTest(args[1]);
        } else if (args.length == 2) {
            searchX(args[0], args[1]);
        } else {
            System.out.println("Uso: App [--test N | <p> <dof>]");
            System.exit(1);
        }
    }

    /** Ejecuta un solo test (1 a 4) del programa 7. */
    private static void runSingleTest(String text) {
        try {
            int testNumber = Integer.parseInt(text);
            new Logic().logic3a(testNumber);
        } catch (NumberFormatException e) {
            System.out.println("El numero de test debe ser un entero de 1 a 4: " + text);
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    /** Búsqueda del programa 6: x tal que la integral de la t de 0 a x sea p. */
    private static void searchX(String pText, String dofText) {
        try {
            double p = Double.parseDouble(pText);
            int dof = Integer.parseInt(dofText);
            double x = new TSearch(p, dof, E).findX();
            System.out.println(String.format(Locale.US,
                    "p = %.5f, dof = %d  ->  x = %.5f", p, dof, x));
        } catch (NumberFormatException e) {
            System.out.println("p debe ser decimal con punto (ej. 0.45) y dof entero (ej. 15).");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
