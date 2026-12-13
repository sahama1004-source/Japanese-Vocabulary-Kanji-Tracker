package com.japanesevocab.service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.nio.charset.StandardCharsets;

import com.japanesevocab.model.Vocabulary;
import com.japanesevocab.model.JLPTLevel;

public class VocabularyFileManager {

    public void saveVocabulary(Vocabulary vocabulary) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(
                        "vocabulary.txt",
                        StandardCharsets.UTF_8,
                        true))) {

            writer.write(vocabulary.getWord() + ","
                    + vocabulary.getReading() + ","
                    + vocabulary.getMeaning() + ","
                    + vocabulary.getJlptLevel());

            writer.newLine();

        } catch (IOException e) {

            System.out.println("Error saving vocabulary.");
        }
    }

    public ArrayList<Vocabulary> loadVocabulary() {

        ArrayList<Vocabulary> vocabularyList =
                new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(
                        "vocabulary.txt",
                        StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",", -1);

                // Check whether the line has exactly 4 fields
                if (parts.length != 4) {

                    System.out.println(
                            "Skipping malformed vocabulary line: "
                            + line);

                    continue;
                }

                String word = parts[0].trim();
                String reading = parts[1].trim();
                String meaning = parts[2].trim();

            if (word.isEmpty()|| reading.isEmpty()|| meaning.isEmpty()) {

            System.out.println("Skipping vocabulary with empty field: "+ line);

                continue;
            }

                JLPTLevel jlptLevel;

                try {

                    jlptLevel =
                            JLPTLevel.valueOf(parts[3]);

                } catch (IllegalArgumentException e) {

                    System.out.println(
                            "Skipping vocabulary with invalid JLPT level: "
                            + line);

                    continue;
                }

                Vocabulary vocabulary = new Vocabulary(
                        word,
                        reading,
                        meaning,
                        jlptLevel
                );

                vocabularyList.add(vocabulary);
            }

        } catch (IOException e) {

            System.out.println(
                    "No saved vocabulary found yet.");
        }

        return vocabularyList;
    }

    public void saveAllVocabulary(
            HashMap<String, Vocabulary> vocabularyMap) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(
                        "vocabulary.txt",
                        StandardCharsets.UTF_8))) {

            for (Vocabulary vocabulary :
                    vocabularyMap.values()) {

                writer.write(vocabulary.getWord() + ","
                        + vocabulary.getReading() + ","
                        + vocabulary.getMeaning() + ","
                        + vocabulary.getJlptLevel());

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error saving vocabulary.");
        }
    }
}