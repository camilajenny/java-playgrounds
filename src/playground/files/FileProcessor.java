package playground.files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileProcessor {
    public static void main(String[] args) {
        var f = new FileProcessor();
        try {
            f.writeFile(args[0]);
            f.readFile(args[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void writeFile(String fileName) throws Exception {
        Path parentDir = Paths.get(fileName).getParent();
        if(Files.notExists(parentDir)) {
            Files.createDirectories(parentDir);
        }
        try (var pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("Hello Spain!");
        }
    }

    private void readFile(String fileName) throws Exception {
        try (var br = new BufferedReader(new FileReader(fileName))) {
            System.out.println(br.readLine());
        }
    }
}
