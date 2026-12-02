package javareverse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas del programa 7 (Regression): un solo assert por prueba.
 * Tests 1 y 2: valores esperados de la Tabla 2 del PDF 7a.
 * Tests 3 y 4: el PDF no da valores (n/a); los esperados se calcularon con una
 * implementación independiente (Python/scipy) para los datos de las actividades 2a y 3a.
 */
class RegressionTest {

    // Tabla 1 del PDF 7a
    private static final double[] PROXY = {130, 650, 99, 150, 128, 302, 95, 945, 368, 961};
    private static final double[] LOC = {186, 699, 132, 272, 291, 331, 199, 1890, 788, 1601};
    private static final double[] HOURS = {15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2};

    // Programas 3 a 6
    private static final double[] PROXY_3_6 = {250, 310, 500, 550};
    private static final double[] LOC_3_6 = {260, 328, 512, 480};
    private static final double[] HOURS_3_6 = {8.5, 6.0, 13.0, 18.0};

    private Regression test1() { return calc(PROXY, LOC, 386); }
    private Regression test2() { return calc(PROXY, HOURS, 386); }
    private Regression test3() { return calc(PROXY_3_6, LOC_3_6, 400); }
    private Regression test4() { return calc(PROXY_3_6, HOURS_3_6, 400); }

    private Regression calc(double[] x, double[] y, double xk) {
        Regression regression = new Regression(x, y);
        regression.calculate(xk);
        return regression;
    }

    // ---------- Test 1 (proxy vs LOC, xk = 386) ----------

    @Test
    @DisplayName("Test 1: r(x,y)")
    void test1R() {
        assertEquals(0.954496574, test1().getR(), 1e-06);
    }

    @Test
    @DisplayName("Test 1: r^2")
    void test1RSquared() {
        assertEquals(0.91106371, test1().getRSquared(), 1e-06);
    }

    @Test
    @DisplayName("Test 1: tail area")
    void test1TailArea() {
        assertEquals(1.77517E-05, test1().getTailArea(), 1e-09);
    }

    @Test
    @DisplayName("Test 1: beta0")
    void test1Beta0() {
        assertEquals(-22.55253275, test1().getBeta0(), 1e-06);
    }

    @Test
    @DisplayName("Test 1: beta1")
    void test1Beta1() {
        assertEquals(1.727932426, test1().getBeta1(), 1e-06);
    }

    @Test
    @DisplayName("Test 1: yk")
    void test1Yk() {
        assertEquals(644.4293838, test1().getYk(), 1e-06);
    }

    @Test
    @DisplayName("Test 1: Range")
    void test1Range() {
        assertEquals(230.0017197, test1().getRange(), 1e-05);
    }

    @Test
    @DisplayName("Test 1: UPI (70%)")
    void test1Upi() {
        assertEquals(874.4311035, test1().getUPI(), 1e-05);
    }

    @Test
    @DisplayName("Test 1: LPI (70%)")
    void test1Lpi() {
        assertEquals(414.427664, test1().getLPI(), 1e-05);
    }

    // ---------- Test 2 (proxy vs horas, xk = 386) ----------

    @Test
    @DisplayName("Test 2: r(x,y)")
    void test2R() {
        assertEquals(0.933306898, test2().getR(), 1e-06);
    }

    @Test
    @DisplayName("Test 2: r^2")
    void test2RSquared() {
        assertEquals(0.871061766, test2().getRSquared(), 1e-06);
    }

    @Test
    @DisplayName("Test 2: tail area")
    void test2TailArea() {
        assertEquals(7.98203E-05, test2().getTailArea(), 1e-09);
    }

    @Test
    @DisplayName("Test 2: beta0")
    void test2Beta0() {
        assertEquals(-4.038881575, test2().getBeta0(), 1e-06);
    }

    @Test
    @DisplayName("Test 2: beta1")
    void test2Beta1() {
        assertEquals(0.16812665, test2().getBeta1(), 1e-06);
    }

    @Test
    @DisplayName("Test 2: yk")
    void test2Yk() {
        assertEquals(60.85800528, test2().getYk(), 1e-06);
    }

    @Test
    @DisplayName("Test 2: Range")
    void test2Range() {
        assertEquals(27.55764748, test2().getRange(), 1e-05);
    }

    @Test
    @DisplayName("Test 2: UPI (70%)")
    void test2Upi() {
        assertEquals(88.41565276, test2().getUPI(), 1e-05);
    }

    @Test
    @DisplayName("Test 2: LPI (70%)")
    void test2Lpi() {
        assertEquals(33.3003578, test2().getLPI(), 1e-05);
    }

    // ---------- Test 3 (proxy vs LOC, programas 3-6, xk = 400) ----------

    @Test
    @DisplayName("Test 3: r(x,y)")
    void test3R() {
        assertEquals(0.967060357, test3().getR(), 1e-06);
    }

    @Test
    @DisplayName("Test 3: r^2")
    void test3RSquared() {
        assertEquals(0.9352057341, test3().getRSquared(), 1e-06);
    }

    @Test
    @DisplayName("Test 3: tail area")
    void test3TailArea() {
        assertEquals(0.03293964299, test3().getTailArea(), 1e-09);
    }

    @Test
    @DisplayName("Test 3: beta0")
    void test3Beta0() {
        assertEquals(71.27705113, test3().getBeta0(), 1e-06);
    }

    @Test
    @DisplayName("Test 3: beta1")
    void test3Beta1() {
        assertEquals(0.8042806183, test3().getBeta1(), 1e-06);
    }

    @Test
    @DisplayName("Test 3: yk")
    void test3Yk() {
        assertEquals(392.9892985, test3().getYk(), 1e-06);
    }

    @Test
    @DisplayName("Test 3: Range")
    void test3Range() {
        assertEquals(58.26880485, test3().getRange(), 1e-05);
    }

    @Test
    @DisplayName("Test 3: UPI (70%)")
    void test3Upi() {
        assertEquals(451.2581033, test3().getUPI(), 1e-05);
    }

    @Test
    @DisplayName("Test 3: LPI (70%)")
    void test3Lpi() {
        assertEquals(334.7204936, test3().getLPI(), 1e-05);
    }

    // ---------- Test 4 (proxy vs horas, programas 3-6, xk = 400) ----------

    @Test
    @DisplayName("Test 4: r(x,y)")
    void test4R() {
        assertEquals(0.9015163232, test4().getR(), 1e-06);
    }

    @Test
    @DisplayName("Test 4: r^2")
    void test4RSquared() {
        assertEquals(0.8127316811, test4().getRSquared(), 1e-06);
    }

    @Test
    @DisplayName("Test 4: tail area")
    void test4TailArea() {
        assertEquals(0.09848367675, test4().getTailArea(), 1e-09);
    }

    @Test
    @DisplayName("Test 4: beta0")
    void test4Beta0() {
        assertEquals(-1.842251288, test4().getBeta0(), 1e-06);
    }

    @Test
    @DisplayName("Test 4: beta1")
    void test4Beta1() {
        assertEquals(0.0328378914, test4().getBeta1(), 1e-06);
    }

    @Test
    @DisplayName("Test 4: yk")
    void test4Yk() {
        assertEquals(11.29290527, test4().getYk(), 1e-06);
    }

    @Test
    @DisplayName("Test 4: Range")
    void test4Range() {
        assertEquals(4.338580144, test4().getRange(), 1e-05);
    }

    @Test
    @DisplayName("Test 4: UPI (70%)")
    void test4Upi() {
        assertEquals(15.63148542, test4().getUPI(), 1e-05);
    }

    @Test
    @DisplayName("Test 4: LPI (70%)")
    void test4Lpi() {
        assertEquals(6.954325127, test4().getLPI(), 1e-05);
    }

    // ---------- Validaciones ----------

    @Test
    @DisplayName("Menos de 3 pares de datos lanza excepción")
    void tooFewPoints() {
        assertThrows(IllegalArgumentException.class,
                () -> new Regression(new double[] {1, 2}, new double[] {1, 2}));
    }

    @Test
    @DisplayName("x e y de distinto tamaño lanza excepción")
    void differentLengths() {
        assertThrows(IllegalArgumentException.class,
                () -> new Regression(new double[] {1, 2, 3}, new double[] {1, 2}));
    }
}
