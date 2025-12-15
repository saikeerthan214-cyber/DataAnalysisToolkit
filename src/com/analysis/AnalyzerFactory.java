package com.analysis;

public class AnalyzerFactory {

    public static Analyzer create(String op) {
        op = op.toLowerCase();

        switch (op) {
            case "sum": return new SumAnalyzer();
            case "avg":
            case "mean": return new MeanAnalyzer();
            case "variance": return new VarianceAnalyzer();
            case "cov": return new CovarianceAnalyzer();
            case "reg": return new RegressionAnalyzer();
        }

        throw new IllegalArgumentException("Unknown operation: " + op);
    }
}
