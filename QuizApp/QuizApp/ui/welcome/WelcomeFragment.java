package com.example.myapplication.ui.welcome;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.myapplication.R;
import com.example.myapplication.databinding.FragmentWelcomeBinding;
import com.example.myapplication.ui.quizz.QuizzFragment;

public class WelcomeFragment extends Fragment {

    private FragmentWelcomeBinding binding;

    public WelcomeFragment() {}

    public static WelcomeFragment newInstance() {
        return new WelcomeFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentWelcomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Bouton désactivé par défaut
        binding.playButton.setEnabled(false);

        // Activer le bouton dès que le pseudo est saisi
        binding.usernameEditText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                binding.playButton.setEnabled(!s.toString().trim().isEmpty());
            }
        });

        // Lancer le quiz au clic
        binding.playButton.setOnClickListener(v -> {
            String username = binding.usernameEditText.getText().toString().trim();
            String theme = getSelectedTheme();
            String difficulty = getSelectedDifficulty();

            QuizzFragment quizzFragment = QuizzFragment.newInstance(username, theme, difficulty);
            FragmentManager fragmentManager = getParentFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.replace(R.id.fragment_container_view, quizzFragment);
            fragmentTransaction.addToBackStack(null);
            fragmentTransaction.commit();
        });
    }

    private String getSelectedTheme() {
        int checkedId = binding.themeGroup.getCheckedRadioButtonId();
        if (checkedId == R.id.radioGaming) return "gaming";
        if (checkedId == R.id.radioPopCulture) return "popculture";
        return "sport"; // défaut
    }

    private String getSelectedDifficulty() {
        int checkedId = binding.difficultyGroup.getCheckedRadioButtonId();
        if (checkedId == R.id.radioMedium) return "medium";
        if (checkedId == R.id.radioHard) return "hard";
        return "easy"; // défaut
    }
}
