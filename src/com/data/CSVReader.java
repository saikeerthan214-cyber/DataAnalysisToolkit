package com.data;

import com.exceptions.MalformedDataException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static TableData read(String path) throws IOException, MalformedDataException {

        BufferedReader br = new BufferedReader(new FileReader(path));

        String header = br.readLine();
        if (header == null) {
            br.close();
            throw new MalformedDataException("CSV file is empty.");
        }

        String[] columnNames = header.split(",");

        int rowCount = 0;
        String temp;
        while ((temp = br.readLine()) != null) {
            if (!temp.trim().isEmpty()) rowCount++;
        }
        br.close();

        // Read numeric data
        br = new BufferedReader(new FileReader(path));
        br.readLine(); // skip header

        double[][] data = new double[columnNames.length][rowCount];
        int r = 0;

        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split(",");

            if (parts.length != columnNames.length) {
                br.close();
                throw new MalformedDataException("Row " + r + " has incorrect number of columns.");
            }

            for (int c = 0; c < parts.length; c++) {
                try {
                    data[c][r] = Double.parseDouble(parts[c]);
                } catch (NumberFormatException e) {
                    br.close();
                    throw new MalformedDataException("Non-numeric data at row " + r + ", column " + c);
                }
            }
            r++;
        }

        br.close();
        return new TableData(columnNames, data);
    }
}
