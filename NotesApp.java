package NotesApp;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class NotesApp {
    public static void main(String[] args) {
        
        String fileName = "notes.txt";
        
        // Notes that we want to write
        String notes = "Hello, these are my notes.\nI am learning Java file handling.\nBye!";

        // Writing to file
        try {
            FileWriter fw = new FileWriter(fileName);
            fw.write(notes);
            fw.close();
            System.out.println("Notes written successfully!");
        } catch (IOException e) {
            System.out.println("Error while writing file: " + e);
        }

        // Reading from file
        System.out.println("\nReading notes from file:");
        try {
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close(); // closing reader
            fr.close();
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e);
        }
    }
}
