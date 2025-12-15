package com.app;

import com.data.CSVReader;
import com.data.TableData;
import com.analysis.Analyzer;
import com.analysis.AnalyzerFactory;
import com.exceptions.MalformedDataException;
import com.exceptions.MissingColumnException;
import com.io.ResultWriter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter CSV file path: ");
            String path = sc.nextLine();

            TableData ds = CSVReader.read(path);

            System.out.println("\nColumns:");
            for (int i = 0; i < ds.getColumnNames().length; i++) {
                System.out.println(i + ": " + ds.getColumnNames()[i]);
            }

            System.out.print("\nEnter operation (sum/avg/variance/cov/reg): ");
            String op = sc.nextLine();

            Analyzer analyzer = AnalyzerFactory.create(op);

            double result;

            if (op.equals("cov") || op.equals("reg")) {
                System.out.print("X column index: ");
                int x = sc.nextInt();
                System.out.print("Y column index: ");
                int y = sc.nextInt();
                result = analyzer.compute(ds.getColumn(x), ds.getColumn(y));
            } else {
                System.out.print("Column index: ");
                int c = sc.nextInt();
                result = analyzer.compute(ds.getColumn(c));
            }

            ResultWriter.write("analysis.txt", op + " = " + result);
            System.out.println("\nSaved to analysis.txt");

        } catch (MalformedDataException | MissingColumnException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
