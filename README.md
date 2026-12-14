Japanese Vocabulary & Kanji Tracker 🇯🇵

A Java-based application designed to help Japanese language learners manage, organise, and practise Japanese vocabulary and Kanji.

📌 Project Overview

The Japanese Vocabulary & Kanji Tracker is a console-based application developed using Java. It helps learners maintain their Japanese vocabulary, organise words according to JLPT levels, and improve their learning through practice and quiz features.

The project demonstrates the practical application of Object-Oriented Programming, Java Collections, and File Handling.

✨ Features

- Add Vocabulary: Add new Japanese words with their readings, meanings, and JLPT levels.
- Search Vocabulary: Find stored Japanese vocabulary.
- Update Vocabulary: Modify existing vocabulary meanings.
- Delete Vocabulary: Remove unwanted entries.
- Display Vocabulary: View vocabulary in sorted order.
- JLPT Level Filtering: Search vocabulary according to JLPT levels (N5–N1).
- Duplicate Prevention: Prevent duplicate vocabulary entries.
- Statistics: View vocabulary learning statistics.
- Quiz: Practise Japanese vocabulary through quiz functionality.
- File Handling: Store and manage vocabulary data using text files.

🛠️ Technologies Used

- Java 17
- Visual Studio Code
- Java Collections Framework
- File Handling

📚 Java Concepts Applied

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation
- Constructors and Methods
- HashMap
- HashSet
- Enum
- Exception Handling
- File Handling

📂 Project Structure

Japanese vocabulary/
│
├── src/
│   └── com/
│       └── japanesevocab/
│           ├── model/
│           │   ├── AddVocabularyResult.java
│           │   ├── JLPTLevel.java
│           │   └── Vocabulary.java
│           │
│           ├── service/
│           │   ├── PracticeFileManager.java
│           │   ├── VocabularyFileManager.java
│           │   └── VocabularyManager.java
│           │
│           ├── Main.java
│           └── EncodingCheck.java
│
├── vocabulary.txt
├── practice.txt
└── .gitignore

▶️ How to Run

1. Install Java JDK 17 or later.
2. Clone or download this repository.
3. Open the project folder in Visual Studio Code.
4. Open "Main.java".
5. Run the application using the Java extension or terminal.

🧪 Testing

The application has undergone functional testing, including checks for:

- Adding and searching vocabulary.
- Duplicate vocabulary entries.
- Invalid JLPT levels.
- Empty fields.
- Malformed vocabulary data.
- File handling and data validation.

Most of the planned testing has been completed.

🎯 Project Objective

To develop a simple and organised Java application that supports Japanese vocabulary learning while demonstrating practical programming skills and object-oriented design.

👩‍💻 Developer

Sahama Begam S

B.E. Computer Science and Engineering

SRM TRP Engineering College

---

⭐ Thank you for visiting my project!
