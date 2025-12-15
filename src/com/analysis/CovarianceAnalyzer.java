package com.analysis;

public class CovarianceAnalyzer implements Analyzer {
    private StatAnalyzer core = new StatAnalyzer();

    @Override
    public double compute(double[]... cols) {
        return core.covariance(cols[0], cols[1]);
    }
}
