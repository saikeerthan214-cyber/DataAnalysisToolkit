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

            // clear previous results
            ResultWriter.clear("analysis.txt");

            System.out.println("\nColumns:");
            for (int i = 0; i < ds.getColumnNames().length; i++) {
                System.out.println(i + ": " + ds.getColumnNames()[i]);
            }

            while (true) {

                System.out.println("\nChoose operation:");
                System.out.println("1. Sum");
                System.out.println("2. Average");
                System.out.println("3. Variance");
                System.out.println("4. Covariance");
                System.out.println("5. Regression");
                System.out.println("0. Exit");

                System.out.print("Enter choice: ");
                String choice = sc.nextLine();

                if (choice.equals("0")) {
                    ResultWriter.display("analysis.txt");
                    System.out.println("\nExiting program...");
                    break;
                }

                Analyzer analyzer = AnalyzerFactory.create(choice);
                double result;
                String opName;

                if (choice.equals("4") || choice.equals("5")) {
                    System.out.print("X column index: ");
                    int x = sc.nextInt();
                    System.out.print("Y column index: ");
                    int y = sc.nextInt();
                    sc.nextLine();

                    result = analyzer.compute(ds.getColumn(x), ds.getColumn(y));
                    opName = choice.equals("4") ? "Covariance" : "Regression";

                } else {
                    System.out.print("Column index: ");
                    int c = sc.nextInt();
                    sc.nextLine();

                    result = analyzer.compute(ds.getColumn(c));

                    opName = switch (choice) {
                        case "1" -> "Sum";
                        case "2" -> "Average";
                        case "3" -> "Variance";
                        default -> "Unknown";
                    };
                }

                System.out.println(opName + " = " + result);
                ResultWriter.write("analysis.txt", opName + " = " + result);
                System.out.println("Saved to analysis.txt");
            }

        } catch (MalformedDataException | MissingColumnException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
