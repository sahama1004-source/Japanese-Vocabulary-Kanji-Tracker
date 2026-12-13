package com.japanesevocab;

import java.util.ArrayList;
import java.util.Scanner;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.HashSet;
import com.japanesevocab.model.AddVocabularyResult;
import com.japanesevocab.model.JLPTLevel;
import com.japanesevocab.model.Vocabulary;
import com.japanesevocab.service.VocabularyFileManager;
import com.japanesevocab.service.VocabularyManager;
import com.japanesevocab.service.PracticeFileManager;
import java.util.Collections;

public class Main {

    public static boolean isJapaneseText(String text) {
        return text.matches(".*[一-龯].*")
            || text.matches(".*[ぁ-ん].*")
            || text.matches(".*[ァ-ン].*");
}
    

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        VocabularyManager manager = new VocabularyManager();

        VocabularyFileManager fileManager = new VocabularyFileManager();

        PracticeFileManager practiceFileManager = new PracticeFileManager();

        ArrayList<Vocabulary> savedVocabulary =fileManager.loadVocabulary();
        
              for (Vocabulary vocabulary : savedVocabulary) {

            manager.addVocabulary(vocabulary);
        }

        
        System.out.println("==================================");
        System.out.println(" Japanese Vocabulary & Kanji Tracker");
        System.out.println("==================================");

        System.out.println("Welcome! This application helps you manage your Japanese vocabulary and kanji.");
        System.out.println("ようこそ！");
        ArrayList<Vocabulary> practiceList = new ArrayList<>();

        ArrayList<String> savedPracticeWords = practiceFileManager.loadPracticeList();

        for (String word : savedPracticeWords) {

            Vocabulary vocabulary =manager.getAllVocabulary().get(word);

            if (vocabulary != null) {

                practiceList.add(vocabulary);
            }
        }
        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("1. Search Vocabulary");
            System.out.println("2. Add Vocabulary");
            System.out.println("3. Display All Vocabulary");
            System.out.println("4. Update Meaning");
            System.out.println("5. Delete Vocabulary");
            System.out.println("6. Search by JLPT Level");
            System.out.println("7. View Statistics");
            System.out.println("8. Vocabulary Quiz");
            System.out.println("9. Flashcard Review");
            System.out.println("10. Practice Weak Words");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            if (scanner.hasNextInt()) {

                choice = scanner.nextInt();

                if (choice < 1 || choice > 11) {

                    System.out.println(
                            "Please enter a number from 1 to 11.");

                    continue;
                }

            } else {

                System.out.println("Please enter a number from 1 to 11.");

                scanner.next();

                continue;
            }

            scanner.nextLine();

            if (choice == 1) {

                System.out.print("Enter Japanese word, reading, or meaning: ");
                String searchText = scanner.nextLine().trim();

            if (searchText.isEmpty()) {

                System.out.println("Search cannot be empty.");

            }
            else {

            ArrayList<Vocabulary> matchingVocabulary =
            manager.findMatchingVocabulary(searchText);

            if (matchingVocabulary.isEmpty()) {

                System.out.println("Vocabulary not found.");

            }
            else {

                System.out.println();
                System.out.println("Matching Vocabulary:");
                System.out.println("----------------------------");

            for (Vocabulary vocabulary :matchingVocabulary) {

                System.out.println("Word: "+ vocabulary.getWord());

                System.out.println("Reading: "+ vocabulary.getReading());

                System.out.println("Meaning: "+ vocabulary.getMeaning());

                System.out.println("JLPT Level: "+ vocabulary.getJlptLevel());

                System.out.println("----------------------------");
            }
        }
    }
}
            else if (choice == 2) {

                String word;

                while (true) {

                    System.out.print("Enter Japanese word: ");

                    word = scanner.nextLine().trim();

                    if (word.isEmpty()) {

                        System.out.println( "Japanese word cannot be empty. Please try again.");

                    } 
                    else if (!isJapaneseText(word)) {

                        System.out.println("Please enter a Japanese word using Hiragana, Katakana, or Kanji.");

                    } 
                    else {

                        break;
                    }
                }

                String reading;

                while (true) {

                    System.out.print("Enter reading: ");

                    reading = scanner.nextLine().trim();

                    if (reading.isEmpty()) {

                        System.out.println("Reading cannot be empty. Please try again.");

                    }
                     else if (!isJapaneseText(reading)) {

                        System.out.println(
                                "Please enter the reading using Hiragana, Katakana, or Kanji.");

                    }
                     else {

                        break;
                    }
                }

                String meaning;

                while (true) {

                    System.out.print("Enter meaning: ");

                    meaning = scanner.nextLine().trim();

                    if (meaning.isEmpty()) {

                        System.out.println(
                                "Meaning cannot be empty. Please try again.");

                    } 
                    else {

                        break;
                    }
                }

                boolean validLevel = false;

                JLPTLevel jlptLevel = null;

                while (!validLevel) {

                    System.out.println();
                    System.out.println("Select JLPT level:");
                    System.out.println("1. N5");
                    System.out.println("2. N4");
                    System.out.println("3. N3");
                    System.out.println("4. N2");
                    System.out.println("5. N1");

                    System.out.print("Enter level: ");

                    int levelChoice;

                    if (scanner.hasNextInt()) {

                        levelChoice = scanner.nextInt();

                    } 
                    else {

                        System.out.println(
                                "Please enter a valid number from 1 to 5.");

                        scanner.next();

                        continue;
                    }

                    if (levelChoice == 1) {

                        jlptLevel = JLPTLevel.N5;

                    } 
                    else if (levelChoice == 2) {

                        jlptLevel = JLPTLevel.N4;

                    }
                     else if (levelChoice == 3) {

                        jlptLevel = JLPTLevel.N3;

                    } 
                    else if (levelChoice == 4) {

                        jlptLevel = JLPTLevel.N2;

                    }
                     else if (levelChoice == 5) {

                        jlptLevel = JLPTLevel.N1;

                    } 
                    else {

                        System.out.println(
                                "Invalid JLPT level. Please try again.");

                        continue;
                    }

                    validLevel = true;
                }

                scanner.nextLine();

                Vocabulary vocabulary = new Vocabulary( word,reading,
                        meaning, jlptLevel
                );

                AddVocabularyResult result =manager.addVocabulary(vocabulary);

            if (result == AddVocabularyResult.SUCCESS) {

                fileManager.saveVocabulary(vocabulary);

                System.out.println("Vocabulary added successfully.");
            } 
            else if (result == AddVocabularyResult.DUPLICATE_WORD) {

                System.out.println("This Japanese word already exists.");
            } 
            else if (result == AddVocabularyResult.DUPLICATE_READING) {

                System.out.println("This reading already exists. Please use a different reading.");
            }

            } 
            else if (choice == 3) {

                System.out.println();
                System.out.println("All Vocabulary:");

                if (manager.getAllVocabulary().isEmpty()) {

                    System.out.println(
                            "No vocabulary available.");

                } 
                else {

                    ArrayList<Vocabulary> sortedVocabulary =
                manager.getVocabularySortedByWord();

                    for (Vocabulary vocabulary : sortedVocabulary){

                        System.out.println("----------------------------");
                        System.out.println("Word: "
                                + vocabulary.getWord());
                        System.out.println("Reading: "
                                + vocabulary.getReading());
                        System.out.println("Meaning: "
                                + vocabulary.getMeaning());
                        System.out.println("JLPT Level: "
                                + vocabulary.getJlptLevel());
                    }
                }

            } 
            else if (choice == 4) {

    String word;

    while (true) {

        System.out.print("Enter the Japanese word to update: ");

        word = scanner.nextLine().trim();

        if (word.isEmpty()) {

            System.out.println(
                    "Japanese word cannot be empty. Please try again.");

        } else if (!isJapaneseText(word)) {

            System.out.println(
                    "Please enter a Japanese word using Hiragana, Katakana, or Kanji.");

        } else {

            break;
        }
    }

    String newMeaning;

    while (true) {

        System.out.print("Enter new meaning: ");

        newMeaning = scanner.nextLine().trim();

        if (newMeaning.isEmpty()) {

            System.out.println(
                    "Meaning cannot be empty. Please try again.");

        } else {

            break;
        }
    }

    boolean updated =
            manager.updateMeaning(word, newMeaning);

    if (updated) {

        fileManager.saveAllVocabulary(
                manager.getAllVocabulary());

        System.out.println(
                "Meaning updated successfully.");

    } else {

        System.out.println(
                "Japanese word not found.");
    }
}
            else if (choice == 5) {

                System.out.print(
                        "Enter Japanese word, reading, or meaning to delete: ");

                String searchText = scanner.nextLine().trim();

                ArrayList<Vocabulary> matchingVocabulary =
                        manager.findMatchingVocabulary(searchText);

                if (matchingVocabulary.isEmpty()) {

                    System.out.println( "No matching vocabulary found.");

                }
                else if (matchingVocabulary.size() == 1) {

                    Vocabulary vocabulary = matchingVocabulary.get(0);

                    System.out.println();
                    System.out.println("Vocabulary found:");
                    System.out.println("Word: "
                            + vocabulary.getWord());
                    System.out.println("Reading: "
                            + vocabulary.getReading());
                    System.out.println("Meaning: "
                            + vocabulary.getMeaning());

                    System.out.print(
                            "Do you want to delete this vocabulary? (yes/no): ");

                    String confirmation =
                            scanner.nextLine().trim();

                    if (confirmation.equalsIgnoreCase("yes")) {

                        manager.deleteVocabularyByWord(
                                vocabulary.getWord());

                        fileManager.saveAllVocabulary(
                                manager.getAllVocabulary());

                        System.out.println(
                                "Vocabulary deleted successfully.");

                    }
                     else {

                        System.out.println(
                                "Deletion cancelled.");
                    }

                }
                 else {

                    System.out.println();
                    System.out.println(
                            "Multiple vocabulary entries found:");

                    for (int i = 0;
                            i < matchingVocabulary.size();
                            i++) {

                        Vocabulary vocabulary =
                                matchingVocabulary.get(i);

                        System.out.println(
                                (i + 1) + ". "
                                        + vocabulary.getWord()
                                        + " - "
                                        + vocabulary.getReading()
                                        + " - "
                                        + vocabulary.getMeaning());
                    }

                    System.out.print(
                            "Enter the number of the vocabulary to delete: ");

                    if (scanner.hasNextInt()) {

                        int deleteChoice = scanner.nextInt();

                        scanner.nextLine();

                        if (deleteChoice >= 1
                                && deleteChoice <= matchingVocabulary.size()) {

                            Vocabulary selectedVocabulary =
                                    matchingVocabulary.get(deleteChoice - 1);

                            System.out.print(
                                    "Do you want to delete "
                                            + selectedVocabulary.getWord()
                                            + "? (yes/no): ");

                            String confirmation =
                                    scanner.nextLine().trim();

                            if (confirmation.equalsIgnoreCase("yes")) {

                                manager.deleteVocabularyByWord(
                                        selectedVocabulary.getWord());

                                fileManager.saveAllVocabulary(
                                        manager.getAllVocabulary());

                                System.out.println(
                                        "Vocabulary deleted successfully.");

                            } else {

                                System.out.println(
                                        "Deletion cancelled.");
                            }

                        } else {

                            System.out.println(
                                    "Invalid selection.");
                        }

                    } else {

                        System.out.println(
                                "Please enter a valid number.");

                        scanner.next();
                        scanner.nextLine();
                    }
                }

            } 
            else if (choice == 6) {

                System.out.print("Enter JLPT level (N5, N4, N3, N2, N1): ");

                String levelInput = scanner.nextLine().trim().toUpperCase();

            try {

                JLPTLevel selectedLevel =JLPTLevel.valueOf(levelInput);

                ArrayList<Vocabulary> matchingVocabulary =manager.findByJlptLevel(selectedLevel);

        if (matchingVocabulary.isEmpty()) {

            System.out.println("No vocabulary found for this JLPT level.");

        }
         else {

            System.out.println();
            System.out.println("Vocabulary at " + selectedLevel + ":");

            for (Vocabulary vocabulary : matchingVocabulary) {

                System.out.println("----------------------------");
                System.out.println("Word: "+ vocabulary.getWord());
                System.out.println("Reading: "+ vocabulary.getReading());
                System.out.println("Meaning: "+ vocabulary.getMeaning());
            }
        }

    } catch (IllegalArgumentException e) {

                 System.out.println("Invalid JLPT level. Please enter N5, N4, N3, N2, or N1.");
    }
}
            else if (choice == 7) {
                manager.displayStatistics();
            }
            else if (choice == 8) {
                int score = 0;
                int questionNumber = 1;
                int totalQuestions = manager.getAllVocabulary().size();

                Set<String> askedWords = new HashSet<>();

                if (totalQuestions == 0) {

                System.out.println("No vocabulary available for the quiz.");

        } 
        else {
            while (questionNumber <= totalQuestions) {

                Vocabulary quizVocabulary;

                do {

                    quizVocabulary =manager.getRandomVocabulary();

                }
                 while (askedWords.contains(
                    quizVocabulary.getWord()));
                    askedWords.add(quizVocabulary.getWord());

              
                    if (quizVocabulary == null) {

                 System.out.println("No vocabulary available for the quiz.");
                    break;
                }
              

                 System.out.println();
                 System.out.println("Question " + questionNumber);

                 System.out.println("----------------------------");

                 System.out.println("Word: "+ quizVocabulary.getWord());

                 System.out.println("Reading: "+ quizVocabulary.getReading());

                System.out.print("Enter the meaning: ");

                String answer = scanner.nextLine().trim();

             if (answer.equalsIgnoreCase(quizVocabulary.getMeaning())) {

                System.out.println("Correct! ✓");
                    score++;
             }
             else {

                System.out.println("Incorrect.");
                System.out.println("Correct meaning: "+ quizVocabulary.getMeaning());
            }
            questionNumber++;
        }
            System.out.println();
            System.out.println("Quiz Completed!");
            System.out.println("----------------------------");
            System.out.println("Your Score: "+ score+ " / "+ totalQuestions);
    }
}
            else if (choice == 9) {

                ArrayList<Vocabulary> reviewList =
        new ArrayList<>(manager.getAllVocabulary().values());

            Collections.shuffle(reviewList);

             if (reviewList.isEmpty()) {

            System.out.println("No vocabulary available for flashcard review.");

            }
            else {

                for (Vocabulary flashcard : reviewList) {

            System.out.println();
            System.out.println("Japanese Vocabulary Flashcard");
            System.out.println("----------------------------");

            System.out.println("Word: "+ flashcard.getWord());

            System.out.println("Reading: "+ flashcard.getReading());

            System.out.println();
            System.out.println( "Press Enter to reveal the meaning...");

            scanner.nextLine();

            System.out.println();
            System.out.println("Meaning: "+ flashcard.getMeaning());

            System.out.println();
            System.out.println("Do you know this word?");
            System.out.println("1. I know it");
            System.out.println("2. Need practice");

            System.out.print("Enter your choice: ");

            int reviewChoice = scanner.nextInt();
            scanner.nextLine();

        if (reviewChoice == 1) {

            System.out.println("Great! Keep going! ✓");

        }
        else if (reviewChoice == 2) {

            if (!practiceList.contains(flashcard)) {

                practiceList.add(flashcard);
            }

            ArrayList<String> practiceWords = new ArrayList<>();

        for (Vocabulary vocabulary : practiceList) {

            practiceWords.add(vocabulary.getWord());
        }

            practiceFileManager.savePracticeList(practiceWords);

            System.out.println("Added to practice list.");

        }
    }

}
  }
            else if (choice == 10) {

             if (practiceList.isEmpty()) {

              System.out.println("No words are currently marked for practice.");

            }
            else {

             System.out.println();
             System.out.println("Practice Weak Words");
             System.out.println("----------------------------");
            ArrayList<Vocabulary> completedWords = new ArrayList<>();

            for (Vocabulary vocabulary : practiceList) {

             System.out.println();
             System.out.println("Practice Word");
             System.out.println("----------------------------");

             System.out.println("Word: "+ vocabulary.getWord());

             System.out.println("Reading: "+ vocabulary.getReading());

             System.out.println();
             System.out.println("Press Enter to reveal the meaning...");

             scanner.nextLine();

             System.out.println();
             System.out.println("Meaning: "+ vocabulary.getMeaning());

             System.out.println();
             System.out.println("Do you know this word now?");
             System.out.println("1. I know it now");
             System.out.println("2. Still need practice");

             System.out.print("Enter your choice: ");

             int practiceChoice = scanner.nextInt();
             scanner.nextLine();

            if (practiceChoice == 1) {

             completedWords.add(vocabulary);

             System.out.println("Great! Removing this word from practice.");

            }
            else if (practiceChoice == 2) {

             System.out.println("Okay. This word will remain in your practice list.");

            }
            else {

             System.out.println("Invalid choice.");
            }

        }

            practiceList.removeAll(completedWords);
            ArrayList<String> practiceWords = new ArrayList<>();

        for (Vocabulary vocabulary : practiceList) {

            practiceWords.add(vocabulary.getWord());
        }

            practiceFileManager.savePracticeList(practiceWords);
     }
}
            
           else if (choice == 11) {

                running = false;

                System.out.println("Thank you for using Japanese Vocabulary & Kanji Tracker!");
            }
        }

        scanner.close();
    }
}
