package javareverse;

/**
 * Programa 7: correlación, significancia, regresión lineal, predicción mejorada
 * e intervalo de predicción al 70%.
 *
 * Fórmulas (PDF 7a):
 *   beta1 = (suma(xy) - n*xavg*yavg) / (suma(x^2) - n*xavg^2)
 *   beta0 = yavg - beta1*xavg
 *   r     = (n*suma(xy) - suma(x)*suma(y)) / raiz[(n*suma(x^2) - suma(x)^2) * (n*suma(y^2) - suma(y)^2)]
 *   yk    = beta0 + beta1*xk
 *   Significancia: x = |r|*raiz(n-2) / raiz(1-r^2); p = integral de la t (dof = n-2) de 0 a x;
 *                  tail area = 1 - 2*p
 *   sigma = raiz[ (1/(n-2)) * suma( (yi - beta0 - beta1*xi)^2 ) ]
 *   Range = t(0.35, dof) * sigma * raiz[ 1 + 1/n + (xk - xavg)^2 / suma((xi - xavg)^2) ]
 *   UPI = yk + Range     LPI = yk - Range
 */
public class Regression {

    private static final double SIMPSON_E = 0.0000000001;   // error de la integración de la significancia
    private static final double SEARCH_E = 0.000000001;     // error de la búsqueda de t(0.35, dof)
    private static final double P_70 = 0.35;                // área de 0 a x para el intervalo de 70%

    private double[] dblX;
    private double[] dblY;
    private int intN;
    private double dblXAvg;
    private double dblYAvg;
    private double dblBeta0;
    private double dblBeta1;
    private double dblR;
    private double dblRSquared;
    private double dblTailArea;
    private double dblSigma;
    private double dblRange;
    private double dblXk;
    private double dblYk;
    private double dblUPI;
    private double dblLPI;

    public Regression(double[] dblX, double[] dblY) {
        if (dblX == null || dblY == null || dblX.length != dblY.length) {
            throw new IllegalArgumentException("x e y deben tener la misma cantidad de datos");
        }
        if (dblX.length < 3) {
            throw new IllegalArgumentException("Se necesitan al menos 3 pares de datos");
        }
        this.dblX = dblX;
        this.dblY = dblY;
        this.intN = dblX.length;
    }

    /** Ejecuta todos los cálculos para una estimación xk. */
    public void calculate(double dblXk) {
        this.dblXk = dblXk;
        computeAverages();
        computeBeta1();
        computeBeta0();
        computeCorrelation();
        computeSignificance();
        computePrediction();
        computeSigma();
        computeRange();
    }

    /** Promedios de x e y. */
    public void computeAverages() {
        double sumX = 0.0;
        double sumY = 0.0;
        for (int i = 0; i < intN; i++) {
            sumX += dblX[i];
            sumY += dblY[i];
        }
        dblXAvg = sumX / intN;
        dblYAvg = sumY / intN;
    }

    /** beta1 = (suma(xy) - n*xavg*yavg) / (suma(x^2) - n*xavg^2). */
    public void computeBeta1() {
        double sumXY = 0.0;
        double sumXX = 0.0;
        for (int i = 0; i < intN; i++) {
            sumXY += dblX[i] * dblY[i];
            sumXX += dblX[i] * dblX[i];
        }
        dblBeta1 = (sumXY - intN * dblXAvg * dblYAvg) / (sumXX - intN * dblXAvg * dblXAvg);
    }

    /** beta0 = yavg - beta1*xavg. */
    public void computeBeta0() {
        dblBeta0 = dblYAvg - dblBeta1 * dblXAvg;
    }

    /** Correlación r y r al cuadrado. */
    public void computeCorrelation() {
        double sumX = 0.0;
        double sumY = 0.0;
        double sumXY = 0.0;
        double sumXX = 0.0;
        double sumYY = 0.0;
        for (int i = 0; i < intN; i++) {
            sumX += dblX[i];
            sumY += dblY[i];
            sumXY += dblX[i] * dblY[i];
            sumXX += dblX[i] * dblX[i];
            sumYY += dblY[i] * dblY[i];
        }
        double numerator = intN * sumXY - sumX * sumY;
        double denominator = Math.sqrt((intN * sumXX - sumX * sumX) * (intN * sumYY - sumY * sumY));
        dblR = numerator / denominator;
        dblRSquared = dblR * dblR;
    }

    /**
     * Significancia: x = |r|*raiz(n-2)/raiz(1-r^2); p = integral de la t de 0 a x
     * con n-2 grados de libertad; tail area = 1 - 2*p.
     */
    public void computeSignificance() {
        int dof = intN - 2;
        double x = Math.abs(dblR) * Math.sqrt(dof) / Math.sqrt(1.0 - dblRSquared);
        double p = new SimpsonIntegration(10, SIMPSON_E, dof, x).integrate();
        dblTailArea = 1.0 - 2.0 * p;
    }

    /** yk = beta0 + beta1*xk (predicción mejorada). */
    public void computePrediction() {
        dblYk = dblBeta0 + dblBeta1 * dblXk;
    }

    /** sigma = raiz[ (1/(n-2)) * suma( (yi - beta0 - beta1*xi)^2 ) ]. */
    public void computeSigma() {
        double sum = 0.0;
        for (int i = 0; i < intN; i++) {
            double diff = dblY[i] - dblBeta0 - dblBeta1 * dblX[i];
            sum += diff * diff;
        }
        dblSigma = Math.sqrt(sum / (intN - 2));
    }

    /**
     * Range = t(0.35, dof) * sigma * raiz[1 + 1/n + (xk - xavg)^2 / suma((xi - xavg)^2)].
     * t(0.35, dof) se obtiene con la búsqueda del programa 6 (p = 0.35).
     * UPI = yk + Range, LPI = yk - Range.
     */
    public void computeRange() {
        double t = new TSearch(P_70, intN - 2, SEARCH_E).findX();
        double sumSq = 0.0;
        for (int i = 0; i < intN; i++) {
            sumSq += (dblX[i] - dblXAvg) * (dblX[i] - dblXAvg);
        }
        double root = Math.sqrt(1.0 + 1.0 / intN + ((dblXk - dblXAvg) * (dblXk - dblXAvg)) / sumSq);
        dblRange = t * dblSigma * root;
        dblUPI = dblYk + dblRange;
        dblLPI = dblYk - dblRange;
    }

    // ---- Getters ----
    public double getR() { return dblR; }
    public double getRSquared() { return dblRSquared; }
    public double getTailArea() { return dblTailArea; }
    public double getBeta0() { return dblBeta0; }
    public double getBeta1() { return dblBeta1; }
    public double getYk() { return dblYk; }
    public double getRange() { return dblRange; }
    public double getUPI() { return dblUPI; }
    public double getLPI() { return dblLPI; }
}
