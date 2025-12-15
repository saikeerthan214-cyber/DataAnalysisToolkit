package com.data;

import com.exceptions.MissingColumnException;

public abstract class Dataset {

    public abstract String[] getColumnNames();

    public abstract double[][] getValues();

    public abstract double[] getColumn(int index) throws MissingColumnException;
}
