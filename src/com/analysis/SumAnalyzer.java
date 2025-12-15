package com.analysis;

public class SumAnalyzer implements Analyzer {
    private StatAnalyzer core = new StatAnalyzer();

    @Override
    public double compute(double[]... cols) {
        return core.sum(cols[0]);
    }
}
