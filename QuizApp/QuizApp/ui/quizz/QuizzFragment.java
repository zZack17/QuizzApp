package com.example.myapplication.ui.quizz;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.data.Question;
import com.example.myapplication.databinding.FragmentQuizzBinding;
import com.example.myapplication.injection.ViewModelFactory;
import com.example.myapplication.ui.result.ResultFragment;

import java.util.Arrays;
import java.util.List;

public class QuizzFragment extends Fragment {

    private static final String ARG_USERNAME   = "username";
    private static final String ARG_THEME      = "theme";
    private static final String ARG_DIFFICULTY = "difficulty";

    private QuizzViewModel viewModel;
    private FragmentQuizzBinding binding;

    private String username;
    private String theme;
    private String difficulty;

    public QuizzFragment() {}

    public static QuizzFragment newInstance(String username, String theme, String difficulty) {
        QuizzFragment fragment = new QuizzFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_THEME, theme);
        args.putString(ARG_DIFFICULTY, difficulty);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            username   = getArguments().getString(ARG_USERNAME, "Joueur");
            theme      = getArguments().getString(ARG_THEME, "sport");
            difficulty = getArguments().getString(ARG_DIFFICULTY, "easy");
        }
        viewModel = new ViewModelProvider(this, ViewModelFactory.getInstance())
                .get(QuizzViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentQuizzBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Afficher le pseudo
        binding.usernameText.setText("👤 " + username);

        // Démarrer le quiz
        viewModel.startQuiz(theme, difficulty);

        // Observer la question courante
        viewModel.currentQuestion.observe(getViewLifecycleOwner(), this::updateQuestion);

        // Observer le timer
        viewModel.timerValue.observe(getViewLifecycleOwner(), seconds -> {
            binding.timerText.setText(seconds + "s");
            // Colorer le timer selon l'urgence
            if (seconds <= 5) {
                binding.timerText.setTextColor(Color.RED);
            } else if (seconds <= 10) {
                binding.timerText.setTextColor(Color.parseColor("#FF8800"));
            } else {
                binding.timerText.setTextColor(Color.parseColor("#388e3c"));
            }
        });

        // Observer l'expiration du timer
        viewModel.timerExpired.observe(getViewLifecycleOwner(), expired -> {
            if (expired) {
                onTimerExpired();
            }
        });

        // Observer si c'est la dernière question
        viewModel.isLastQuestion.observe(getViewLifecycleOwner(), isLast -> {
            binding.nextButton.setText(isLast ? "Terminer ✓" : "Suivant →");
        });

        // Réponses
        List<Button> answerButtons = Arrays.asList(
                binding.answer1, binding.answer2, binding.answer3, binding.answer4);

        for (int i = 0; i < answerButtons.size(); i++) {
            final int index = i;
            answerButtons.get(i).setOnClickListener(v -> {
                viewModel.stopTimer();
                updateAnswer(answerButtons.get(index), index);
            });
        }

        // Bouton Suivant / Terminer
        binding.nextButton.setOnClickListener(v -> {
            Boolean isLast = viewModel.isLastQuestion.getValue();
            if (isLast != null && isLast) {
                goToResult();
            } else {
                viewModel.nextQuestion();
                resetQuestion();
            }
        });
    }

    private void updateQuestion(Question question) {
        int current = viewModel.getCurrentIndex() + 1;
        int total   = viewModel.getTotalQuestions();
        binding.questionCounter.setText("Question " + current + "/" + total);
        binding.questionText.setText(question.getQuestion());
        binding.answer1.setText(question.getChoiceList().get(0));
        binding.answer2.setText(question.getChoiceList().get(1));
        binding.answer3.setText(question.getChoiceList().get(2));
        binding.answer4.setText(question.getChoiceList().get(3));
    }

    private void updateAnswer(Button button, int index) {
        Boolean isValid = viewModel.isAnswerValid(index);
        if (isValid) {
            button.setBackgroundColor(Color.parseColor("#388e3c"));
            binding.validityText.setText("✅ Bonne réponse !");
            binding.validityText.setTextColor(Color.parseColor("#388e3c"));
        } else {
            button.setBackgroundColor(Color.parseColor("#c62828"));
            binding.validityText.setText("❌ Mauvaise réponse");
            binding.validityText.setTextColor(Color.parseColor("#c62828"));
            // Afficher la bonne réponse
            highlightCorrectAnswer();
        }
        binding.validityText.setVisibility(View.VISIBLE);
        enableAllAnswers(false);
        binding.nextButton.setVisibility(View.VISIBLE);
    }

    private void highlightCorrectAnswer() {
        Question q = viewModel.currentQuestion.getValue();
        if (q == null) return;
        int correctIndex = q.getAnswerIndex();
        List<Button> buttons = Arrays.asList(
                binding.answer1, binding.answer2, binding.answer3, binding.answer4);
        buttons.get(correctIndex).setBackgroundColor(Color.parseColor("#388e3c"));
    }

    private void onTimerExpired() {
        binding.validityText.setText("⏰ Temps écoulé !");
        binding.validityText.setTextColor(Color.parseColor("#c62828"));
        binding.validityText.setVisibility(View.VISIBLE);
        enableAllAnswers(false);
        highlightCorrectAnswer();
        binding.nextButton.setVisibility(View.VISIBLE);
    }

    private void resetQuestion() {
        List<Button> buttons = Arrays.asList(
                binding.answer1, binding.answer2, binding.answer3, binding.answer4);
        for (Button b : buttons) {
            b.setBackgroundColor(Color.parseColor("#6200EE"));
        }
        binding.validityText.setVisibility(View.INVISIBLE);
        binding.nextButton.setVisibility(View.INVISIBLE);
        enableAllAnswers(true);
    }

    private void enableAllAnswers(boolean enable) {
        binding.answer1.setEnabled(enable);
        binding.answer2.setEnabled(enable);
        binding.answer3.setEnabled(enable);
        binding.answer4.setEnabled(enable);
    }

    private void goToResult() {
        Integer finalScore = viewModel.score.getValue();
        int total = viewModel.getTotalQuestions();
        ResultFragment resultFragment = ResultFragment.newInstance(
                username, finalScore != null ? finalScore : 0, total, theme, difficulty);
        FragmentManager fm = getParentFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container_view, resultFragment);
        ft.commit();
    }
}
