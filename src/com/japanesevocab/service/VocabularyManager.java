package com.japanesevocab.service;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Random;
import com.japanesevocab.model.AddVocabularyResult;
import com.japanesevocab.model.JLPTLevel;
import com.japanesevocab.model.Vocabulary;

public class VocabularyManager {

    private final HashMap<String, Vocabulary> vocabularyMap;
    private final Random random = new Random();

    public VocabularyManager() {
        vocabularyMap = new HashMap<>();
    }

    public AddVocabularyResult addVocabulary(Vocabulary vocabulary) {

    if (vocabularyMap.containsKey(vocabulary.getWord())) {

        return AddVocabularyResult.DUPLICATE_WORD;
    }

    for (Vocabulary existingVocabulary : vocabularyMap.values()) {

        if (existingVocabulary.getReading()
                .equals(vocabulary.getReading())) {

            return AddVocabularyResult.DUPLICATE_READING;
        }
    }

    vocabularyMap.put(vocabulary.getWord(), vocabulary);

    return AddVocabularyResult.SUCCESS;
}

public Vocabulary findVocabulary(String searchText) {

    for (Vocabulary vocabulary : vocabularyMap.values()) {

        if (vocabulary.getWord().equalsIgnoreCase(searchText)
                || vocabulary.getReading().equalsIgnoreCase(searchText)
                || vocabulary.getMeaning().toLowerCase()
                        .contains(searchText.toLowerCase())) {

            return vocabulary;
        }
    }

    return null;
}

    public HashMap<String, Vocabulary> getAllVocabulary() {
        return vocabularyMap;
   }

   public boolean updateMeaning(String searchText, String newMeaning) {

    for (Vocabulary vocabulary : vocabularyMap.values()) {

        if (vocabulary.getWord().equals(searchText)
                || vocabulary.getReading().equals(searchText)) {

            vocabulary.setMeaning(newMeaning);

            return true;
        }
    }

    return false;
}

   public boolean deleteVocabulary(String searchText) {

        String wordToDelete = null;

    for (Vocabulary vocabulary : vocabularyMap.values()) {

        if (vocabulary.getWord().equals(searchText)
                || vocabulary.getReading().equals(searchText)
                || vocabulary.getMeaning().equalsIgnoreCase(searchText)) {

            wordToDelete = vocabulary.getWord();
            break;
        }
    }

    if (wordToDelete != null) {
        vocabularyMap.remove(wordToDelete);
        return true;
    }

    return false;
}
   public ArrayList<Vocabulary> findMatchingVocabulary(String searchText) {

      ArrayList<Vocabulary> matchingVocabulary = new ArrayList<>();

         for (Vocabulary vocabulary : vocabularyMap.values()) {

             if (vocabulary.getWord().equalsIgnoreCase(searchText)
                || vocabulary.getReading().equalsIgnoreCase(searchText)
                || vocabulary.getMeaning().toLowerCase()
                        .contains(searchText.toLowerCase())) {
                matchingVocabulary.add(vocabulary);
        }
    }

    return matchingVocabulary;
}
        public ArrayList<Vocabulary> findByJlptLevel(JLPTLevel jlptLevel) {

            ArrayList<Vocabulary> matchingVocabulary =new ArrayList<>();

        for (Vocabulary vocabulary : vocabularyMap.values()) {

            if (vocabulary.getJlptLevel() == jlptLevel) {

                matchingVocabulary.add(vocabulary);
            }
        }

                return matchingVocabulary;
        }

    
        public void displayStatistics() {

            int totalVocabulary = vocabularyMap.size();

        EnumMap<JLPTLevel, Integer> counts =new EnumMap<>(JLPTLevel.class);

        for (JLPTLevel level : JLPTLevel.values()) {
        counts.put(level, 0);
        }

        for (Vocabulary vocabulary : vocabularyMap.values()) {

            JLPTLevel level = vocabulary.getJlptLevel();

            counts.put(level, counts.get(level) + 1);
        }

        System.out.println("\nVocabulary Statistics");
        System.out.println("----------------------------");
        System.out.println("Total Vocabulary: " + totalVocabulary);

        for (JLPTLevel level : JLPTLevel.values()) {

            int count = counts.get(level);

            double percentage = 0.0;

            if (totalVocabulary > 0) {
                percentage = (count * 100.0) / totalVocabulary;
            }

            System.out.println(String.format("%s Words: %d (%.1f%%)",
                        level,
                        count,
                        percentage
                )
        );
    }
}


        public ArrayList<Vocabulary> getVocabularySortedByWord() {

            ArrayList<Vocabulary> sortedVocabulary =
            new ArrayList<>(vocabularyMap.values());

            sortedVocabulary.sort(Comparator.comparing(Vocabulary::getReading));

                return sortedVocabulary;
    }
        public boolean deleteVocabularyByWord(String word) {

            if (vocabularyMap.containsKey(word)) {

                vocabularyMap.remove(word);
                return true;
         }

            return false;
    }

        public Vocabulary getRandomVocabulary() {

            if (vocabularyMap.isEmpty()) {
                return null;
        }

            ArrayList<Vocabulary> vocabularyList =
                new ArrayList<>(vocabularyMap.values());

            

            int randomIndex =random.nextInt(vocabularyList.size());

                return vocabularyList.get(randomIndex);
        }
}