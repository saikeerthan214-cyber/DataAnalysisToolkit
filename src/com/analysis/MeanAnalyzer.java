package com.analysis;

public class MeanAnalyzer implements Analyzer {
    private StatAnalyzer core = new StatAnalyzer();

    @Override
    public double compute(double[]... cols) {
        return core.mean(cols[0]);
    }
}
