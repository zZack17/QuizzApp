package com.example.myapplication.ui.result;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentResultBinding;
import com.example.myapplication.ui.welcome.WelcomeFragment;

public class ResultFragment extends Fragment {

    private static final String ARG_USERNAME   = "username";
    private static final String ARG_SCORE      = "score";
    private static final String ARG_TOTAL      = "total";
    private static final String ARG_THEME      = "theme";
    private static final String ARG_DIFFICULTY = "difficulty";

    private FragmentResultBinding binding;

    public ResultFragment() {}

    public static ResultFragment newInstance(String username, int score, int total,
                                              String theme, String difficulty) {
        ResultFragment fragment = new ResultFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USERNAME, username);
        args.putInt(ARG_SCORE, score);
        args.putInt(ARG_TOTAL, total);
        args.putString(ARG_THEME, theme);
        args.putString(ARG_DIFFICULTY, difficulty);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentResultBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() == null) return;

        String username   = getArguments().getString(ARG_USERNAME, "Joueur");
        int score         = getArguments().getInt(ARG_SCORE, 0);
        int total         = getArguments().getInt(ARG_TOTAL, 10);
        String theme      = getArguments().getString(ARG_THEME, "sport");
        String difficulty = getArguments().getString(ARG_DIFFICULTY, "easy");

        // Résumé
        binding.resultUsername.setText("🎉 Bravo " + username + " !");
        binding.resultScore.setText(score + " / " + total);
        binding.resultTheme.setText(getThemeLabel(theme) + " • " + getDifficultyLabel(difficulty));

        // Message selon le score
        double percent = (double) score / total;
        if (percent >= 0.8) {
            binding.resultMessage.setText("Excellent ! Tu es un expert 🏆");
            binding.resultScore.setTextColor(Color.parseColor("#388e3c"));
        } else if (percent >= 0.5) {
            binding.resultMessage.setText("Pas mal, continue comme ça ! 💪");
            binding.resultScore.setTextColor(Color.parseColor("#FF8800"));
        } else {
            binding.resultMessage.setText("Retente ta chance, tu vas y arriver ! 😅");
            binding.resultScore.setTextColor(Color.parseColor("#c62828"));
        }

        // Bouton rejouer
        binding.playAgainButton.setOnClickListener(v -> {
            FragmentManager fm = getParentFragmentManager();
            FragmentTransaction ft = fm.beginTransaction();
            ft.replace(R.id.fragment_container_view, WelcomeFragment.newInstance());
            ft.commit();
        });
    }

    private String getThemeLabel(String theme) {
        switch (theme) {
            case "gaming":     return "🎮 Jeux Vidéo";
            case "popculture": return "🎌 Pop Culture";
            default:           return "⚽ Sport";
        }
    }

    private String getDifficultyLabel(String difficulty) {
        switch (difficulty) {
            case "medium": return "Moyen";
            case "hard":   return "Difficile";
            default:       return "Facile";
        }
    }
}
