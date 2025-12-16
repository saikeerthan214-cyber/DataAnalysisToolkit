package com.io;

import java.io.*;

public class ResultWriter {

    // clear file at program start
    public static void clear(String path) throws Exception {
        FileWriter fw = new FileWriter(path, false);
        fw.write("");
        fw.close();
    }

    // append results
    public static void write(String path, String content) throws Exception {
        FileWriter fw = new FileWriter(path, true);
        fw.write(content + System.lineSeparator());
        fw.close();
    }

    // display all results
    public static void display(String path) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        System.out.println("\n--- All Results ---");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
    }
}
