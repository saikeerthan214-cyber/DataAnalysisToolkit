package com.data;

import com.exceptions.MissingColumnException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TableData extends Dataset {

    private String[] columnNames;
    private double[][] values;

    private List<double[]> columnList;

    private Map<String, Double> statsMap = new HashMap<>();

    public TableData(String[] columnNames, double[][] values) {
        this.columnNames = columnNames;
        this.values = values;

        this.columnList = new ArrayList<>();
        for (double[] col : values) {
            columnList.add(col);
        }
    }

    @Override
    public String[] getColumnNames() {
        return columnNames;
    }

    @Override
    public double[][] getValues() {
        return values;
    }

    @Override
    public double[] getColumn(int index) throws MissingColumnException {
        if (index < 0 || index >= values.length) {
            throw new MissingColumnException("Invalid column index: " + index);
        }
        return values[index];
    }

    public List<double[]> getColumnList() {
        return columnList;
    }

    public void putStat(String key, double value) {
        statsMap.put(key, value);
    }

    public Double getStat(String key) {
        return statsMap.get(key);
    }

    public Map<String, Double> getStatsMap() {
        return statsMap;
    }
}
