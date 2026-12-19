package com.example.uihuzaifa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uihuzaifa.data.PreferenceManager;
import com.example.uihuzaifa.databinding.ActivityOnboardingBinding;

public class OnboardingActivity extends AppCompatActivity {
    private ActivityOnboardingBinding binding;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        preferenceManager = new PreferenceManager(this);

        binding.btnGetStarted.setOnClickListener(v -> {
            String name = binding.etName.getText().toString().trim();
            String incomeStr = binding.etIncome.getText().toString().trim();
            String budgetStr = binding.etBudget.getText().toString().trim();
            String savingsStr = binding.etSavings.getText().toString().trim();

            if (name.isEmpty()) name = "Mohammad Huzaifa";
            double income = incomeStr.isEmpty() ? 50000.0 : Double.parseDouble(incomeStr);
            double budget = budgetStr.isEmpty() ? 30000.0 : Double.parseDouble(budgetStr);
            double savings = savingsStr.isEmpty() ? 10000.0 : Double.parseDouble(savingsStr);

            preferenceManager.setUserName(name);
            preferenceManager.setMonthlyIncome(income);
            preferenceManager.setMonthlyBudget(budget);
            preferenceManager.setSavingsGoal(savings);
            preferenceManager.setOnboardingCompleted(true);

            Toast.makeText(this, "Welcome, " + name + "!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(OnboardingActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
