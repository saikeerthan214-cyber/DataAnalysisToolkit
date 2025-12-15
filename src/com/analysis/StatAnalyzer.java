package com.analysis;

public class StatAnalyzer {

    public double sum(double[] data) {
        double total = 0;
        for (double v : data) total += v;
        return total;
    }

    public double mean(double[] data) {
        return sum(data) / data.length;
    }

    public double variance(double[] data) {
        double m = mean(data);
        double total = 0;
        for (double v : data) {
            total += (v - m) * (v - m);
        }
        return total / data.length;
    }

    public double covariance(double[] x, double[] y) {
        double mx = mean(x);
        double my = mean(y);
        double total = 0;
        for (int i = 0; i < x.length; i++) {
            total += (x[i] - mx) * (y[i] - my);
        }
        return total / x.length;
    }

    public double regressionSlope(double[] x, double[] y) {
        double sumXY = 0;
        double sumX2 = 0;
        for (int i = 0; i < x.length; i++) {
            sumXY += x[i] * y[i];
            sumX2 += x[i] * x[i];
        }
        return sumXY / sumX2;
    }
}
