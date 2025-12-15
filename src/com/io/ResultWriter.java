package com.io;

import java.io.FileWriter;

public class ResultWriter {

    public static void write(String path, String content) throws Exception {
        FileWriter fw = new FileWriter(path);
        fw.write(content);
        fw.close();
    }
}
