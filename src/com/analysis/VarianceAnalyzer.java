package com.analysis;

public class VarianceAnalyzer implements Analyzer {
    private StatAnalyzer core = new StatAnalyzer();

    @Override
    public double compute(double[]... cols) {
        return core.variance(cols[0]);
    }
}
