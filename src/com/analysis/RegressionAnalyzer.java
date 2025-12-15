package com.analysis;

public class RegressionAnalyzer implements Analyzer {
    private StatAnalyzer core = new StatAnalyzer();

    @Override
    public double compute(double[]... cols) {
        return core.regressionSlope(cols[0], cols[1]);
    }
}
