package com.example.myapplication.data;

import java.util.List;

public class QuestionRepository {
    private final QuestionBank questionBank;

    public QuestionRepository(QuestionBank questionBank) {
        this.questionBank = questionBank;
    }

    public List<Question> getQuestions(String theme, String difficulty) {
        switch (theme) {
            case "sport":
                switch (difficulty) {
                    case "easy":   return questionBank.getSportEasy();
                    case "medium": return questionBank.getSportMedium();
                    case "hard":   return questionBank.getSportHard();
                }
                break;
            case "gaming":
                switch (difficulty) {
                    case "easy":   return questionBank.getGamingEasy();
                    case "medium": return questionBank.getGamingMedium();
                    case "hard":   return questionBank.getGamingHard();
                }
                break;
            case "popculture":
                switch (difficulty) {
                    case "easy":   return questionBank.getPopCultureEasy();
                    case "medium": return questionBank.getPopCultureMedium();
                    case "hard":   return questionBank.getPopCultureHard();
                }
                break;
        }
        return questionBank.getSportEasy(); // fallback
    }
}
