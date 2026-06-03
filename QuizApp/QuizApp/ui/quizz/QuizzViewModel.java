package com.example.myapplication.ui.quizz;

import android.os.CountDownTimer;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.Question;
import com.example.myapplication.data.QuestionRepository;

import java.util.List;

public class QuizzViewModel extends ViewModel {

    private final QuestionRepository questionRepository;
    private List<Question> questions;
    private Integer currentQuestionIndex = 0;
    private CountDownTimer countDownTimer;

    // Durée du timer selon la difficulté (en ms)
    private long timerDuration = 30000;

    // Observables
    public MutableLiveData<Question> currentQuestion = new MutableLiveData<>();
    public MutableLiveData<Integer> score = new MutableLiveData<>(0);
    public MutableLiveData<Boolean> isLastQuestion = new MutableLiveData<>(false);
    public MutableLiveData<Long> timerValue = new MutableLiveData<>(30L);
    public MutableLiveData<Boolean> timerExpired = new MutableLiveData<>(false);

    public QuizzViewModel(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public void startQuiz(String theme, String difficulty) {
        // Définir la durée du timer selon la difficulté
        switch (difficulty) {
            case "easy":   timerDuration = 30000; break;
            case "medium": timerDuration = 20000; break;
            case "hard":   timerDuration = 12000; break;
        }
        questions = questionRepository.getQuestions(theme, difficulty);
        currentQuestionIndex = 0;
        score.setValue(0);
        isLastQuestion.setValue(false);
        currentQuestion.postValue(questions.get(0));
        startTimer();
    }

    private void startTimer() {
        timerExpired.setValue(false);
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        countDownTimer = new CountDownTimer(timerDuration, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timerValue.postValue(millisUntilFinished / 1000);
            }
            @Override
            public void onFinish() {
                timerValue.postValue(0L);
                timerExpired.postValue(true);
            }
        }.start();
    }

    public void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public void nextQuestion() {
        Integer nextIndex = currentQuestionIndex + 1;
        if (nextIndex >= questions.size()) return;

        if (nextIndex == questions.size() - 1) {
            isLastQuestion.postValue(true);
        }
        currentQuestionIndex = nextIndex;
        currentQuestion.postValue(questions.get(currentQuestionIndex));
        startTimer();
    }

    public Boolean isAnswerValid(Integer answerIndex) {
        Question question = currentQuestion.getValue();
        boolean isValid = question != null && question.getAnswerIndex() == answerIndex;
        Integer currentScore = score.getValue();
        if (currentScore != null && isValid) {
            score.setValue(currentScore + 1);
        }
        return isValid;
    }

    public int getTotalQuestions() {
        return questions != null ? questions.size() : 0;
    }

    public int getCurrentIndex() {
        return currentQuestionIndex;
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
