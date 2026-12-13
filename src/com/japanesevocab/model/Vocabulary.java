package com.japanesevocab.model;

public class Vocabulary {

    private String word;
    private String reading;
    private String meaning;
    private JLPTLevel jlptLevel;

    public Vocabulary(String word, String reading, String meaning, JLPTLevel jlptLevel) {

    this.word = word;
    this.reading = reading;
    this.meaning = meaning;
    this.jlptLevel = jlptLevel;
    }
    public String getWord() {
      return word;
}
    public String getReading() {
      return reading;
}

    public String getMeaning() {
      return meaning;
}

    public JLPTLevel getJlptLevel() {
      return jlptLevel;
}  
    public void setMeaning(String meaning) {
    this.meaning = meaning;
}
}

