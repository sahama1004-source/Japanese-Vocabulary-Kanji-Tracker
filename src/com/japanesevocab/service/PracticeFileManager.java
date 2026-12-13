package com.japanesevocab.service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class PracticeFileManager {
            private final String fileName = "practice.txt";

    public void savePracticeList(ArrayList<String> practiceWords) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName,StandardCharsets.UTF_8))) {

            for (String word : practiceWords) {
                writer.write(word);
                writer.newLine();
            }

        }
        catch (IOException e) {

            System.out.println("Error saving practice list.");
        }
    }

      public ArrayList<String> loadPracticeList() {

        ArrayList<String> practiceWords = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {

            return practiceWords;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file,StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {

                    practiceWords.add(line.trim());
                }
            }

        }
        catch (IOException e) {

            System.out.println("Error loading practice list.");
        }

        return practiceWords;
    }
    
}
