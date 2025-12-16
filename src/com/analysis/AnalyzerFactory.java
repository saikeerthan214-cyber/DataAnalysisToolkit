package com.analysis;

public class AnalyzerFactory {

    public static Analyzer create(String op) {

        op = op.toLowerCase();

        switch (op) {

            case "1":
            case "sum":
                return new SumAnalyzer();

            case "2":
            case "avg":
            case "mean":
                return new MeanAnalyzer();

            case "3":
            case "variance":
                return new VarianceAnalyzer();

            case "4":
            case "cov":
                return new CovarianceAnalyzer();

            case "5":
            case "reg":
                return new RegressionAnalyzer();
        }

        throw new IllegalArgumentException("Unknown operation: " + op);
    }
}
