package javareverse;

import java.util.Locale;

/** Coordina la ejecución de las tres pruebas de la Tabla 1 del PDF 5a. */
public class Logic {

    private int intNumSeg = 10;
    private double dblE = 0.00001;
    private int intDOF;
    private double dblX;

    /**
     * Error aceptable sobre p en la búsqueda del programa 6. Es más estricto que 0.00001:
     * cerca de la cola de la t (p=0.495, dof=4) la curva es casi plana y un error de 1e-5
     * en p equivale a ~0.0025 en x, lo que impediría igualar los 5 decimales de la Tabla 1.
     */
    private static final double DBL_E_SEARCH = 0.0000001;

    /** Ejecuta las pruebas de la Tabla 1, imprime y guarda los resultados. */
    public void logic1a() {
        double[] xs = {1.1, 1.1812, 2.750};
        int[] dofs = {9, 10, 30};
        double[] expected = {0.35006, 0.36757, 0.49500};

        StringBuilder text = new StringBuilder();
        text.append(String.format(Locale.US, "%-8s %-5s %-10s %-10s %-8s%n",
                "x", "dof", "Esperado", "Actual", "NumSeg"));

        for (int t = 0; t < xs.length; t++) {
            dblX = xs[t];
            intDOF = dofs[t];
            intNumSeg = 10;                     // se reinicia en cada prueba

            SimpsonIntegration simpson = new SimpsonIntegration(intNumSeg, dblE, intDOF, dblX);
            double p = simpson.integrate();

            text.append(String.format(Locale.US, "%-8.4f %-5d %-10.5f %-10.5f %-8d%n",
                    dblX, intDOF, expected[t], p, simpson.getNumSeg()));
        }

        System.out.print(text);
        
    }

    /** Programa 6: ejecuta las pruebas de la Tabla 1 del PDF 6a (búsqueda de x dado p). */
    public void logic2a() {
        double[] ps = {0.20, 0.45, 0.495};
        int[] dofs = {6, 15, 4};
        double[] expected = {0.55338, 1.75305, 4.60409};

        StringBuilder text = new StringBuilder();
        text.append(String.format(Locale.US, "%-8s %-5s %-10s %-10s %-6s%n",
                "p", "dof", "x esperado", "x actual", "iter"));

        for (int t = 0; t < ps.length; t++) {
            TSearch search = new TSearch(ps[t], dofs[t], DBL_E_SEARCH);
            double x = search.findX();
            text.append(String.format(Locale.US, "%-8.3f %-5d %-10.5f %-10.5f %-6d%n",
                    ps[t], dofs[t], expected[t], x, search.getIterations()));
        }

        System.out.print(text);
        
    }

    // ---------- Programa 7 ----------

    // Tabla 1 del PDF 7a: programas 1 a 10
    private static final double[] PROXY = {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};
    private static final double[] ACTUAL_LOC = {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601};
    private static final double[] ACTUAL_HOURS = {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2};

    // Programas 3 a 6 (pruebas 3 y 4). Los tamaños de proxy 250 y 310 y el proxy del
    // programa 7 (400) son inventados; el resto sale de los datos de las actividades 2a y 3a.
    private static final double[] PROXY_3_6 = {250, 310, 500, 550};
    private static final double[] LOC_3_6 = {260, 328, 512, 480};
    private static final double[] HOURS_3_6 = {8.5, 6.0, 13.0, 18.0};
    private static final double PROXY_PROGRAM_7 = 400;

    private static final String[] PARAMS = {"r(x,y)", "r^2", "tail area", "beta0", "beta1",
            "yk", "Range", "UPI (70%)", "LPI (70%)"};
    private static final double NA = Double.NaN;

    // Valores esperados de la Tabla 2 del PDF (tests 3 y 4 son n/a)
    private static final double[] EXPECTED_1 = {0.954496574, 0.91106371, 1.77517E-05, -22.55253275,
            1.727932426, 644.4293838, 230.0017197, 874.4311035, 414.427664};
    private static final double[] EXPECTED_2 = {0.933306898, 0.871061766, 7.98203E-05, -4.038881575,
            0.16812665, 60.85800528, 27.55764748, 88.41565276, 33.3003578};
    private static final double[] EXPECTED_NA = {NA, NA, NA, NA, NA, NA, NA, NA, NA};

    /** Programa 7: ejecuta los 4 tests, imprime la tabla y guarda resultados7.txt. */
    public void logic3a() {
        StringBuilder text = new StringBuilder();
        for (int test = 1; test <= 4; test++) {
            runProgram7Test(text, test);
        }
        System.out.print(text);
        
    }

    /** Programa 7: ejecuta solo el test indicado (1 a 4) y guarda resultados7-testN.txt. */
    public void logic3a(int testNumber) {
        StringBuilder text = new StringBuilder();
        runProgram7Test(text, testNumber);
        System.out.print(text);
        
    }

    /** Selecciona los datos del test (1 a 4) y lo ejecuta. */
    private void runProgram7Test(StringBuilder text, int testNumber) {
        switch (testNumber) {
            case 1:
                runTest(text, "Test 1: proxy estimado vs LOC agregadas y modificadas (xk = 386)",
                        PROXY, ACTUAL_LOC, 386, EXPECTED_1);
                break;
            case 2:
                runTest(text, "Test 2: proxy estimado vs horas de desarrollo (xk = 386)",
                        PROXY, ACTUAL_HOURS, 386, EXPECTED_2);
                break;
            case 3:
                runTest(text, "Test 3: proxy estimado vs LOC, programas 3-6 (xk = " + (int) PROXY_PROGRAM_7 + ")",
                        PROXY_3_6, LOC_3_6, PROXY_PROGRAM_7, EXPECTED_NA);
                break;
            case 4:
                runTest(text, "Test 4: proxy estimado vs horas, programas 3-6 (xk = " + (int) PROXY_PROGRAM_7 + ")",
                        PROXY_3_6, HOURS_3_6, PROXY_PROGRAM_7, EXPECTED_NA);
                break;
            default:
                throw new IllegalArgumentException("El test debe ser 1, 2, 3 o 4: " + testNumber);
        }
    }

    /** Calcula una prueba y agrega su tabla (parámetro, esperado, actual) al texto. */
    private void runTest(StringBuilder text, String title, double[] x, double[] y,
                         double xk, double[] expected) {
        Regression regression = new Regression(x, y);
        regression.calculate(xk);
        double[] actual = {regression.getR(), regression.getRSquared(), regression.getTailArea(),
                regression.getBeta0(), regression.getBeta1(), regression.getYk(),
                regression.getRange(), regression.getUPI(), regression.getLPI()};

        text.append(title).append(System.lineSeparator());
        text.append(String.format(Locale.US, "%-10s %-16s %-16s%n", "Parametro", "Esperado", "Actual"));
        for (int i = 0; i < PARAMS.length; i++) {
            String exp = Double.isNaN(expected[i]) ? "n/a" : String.format(Locale.US, "%.9g", expected[i]);
            text.append(String.format(Locale.US, "%-10s %-16s %-16.9g%n", PARAMS[i], exp, actual[i]));
        }
        text.append(System.lineSeparator());
    }
}
