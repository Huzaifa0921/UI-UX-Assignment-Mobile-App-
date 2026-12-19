package com.example.uihuzaifa.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.uihuzaifa.data.DatabaseHelper;
import com.example.uihuzaifa.data.PreferenceManager;
import com.example.uihuzaifa.databinding.DialogAiAssistantBinding;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class AiAssistantBottomSheet extends BottomSheetDialogFragment {
    private DialogAiAssistantBinding binding;
    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogAiAssistantBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        binding.btnClose.setOnClickListener(v -> dismiss());

        binding.btnQ1.setOnClickListener(v -> generateAiResponse("Where did I spend most?"));
        binding.btnQ2.setOnClickListener(v -> generateAiResponse("How can I reduce my expenses?"));
        binding.btnQ3.setOnClickListener(v -> generateAiResponse("Will I exceed my monthly budget?"));

        binding.btnSend.setOnClickListener(v -> {
            String prompt = binding.etPrompt.getText().toString().trim();
            if (!prompt.isEmpty()) {
                generateAiResponse(prompt);
                binding.etPrompt.setText("");
            }
        });
    }

    private void generateAiResponse(String question) {
        double totalExpense = databaseHelper.getTotalExpense();
        double totalIncome = databaseHelper.getTotalIncome();
        double budget = preferenceManager.getMonthlyBudget();
        double foodExpense = databaseHelper.getCategoryExpense("Food");
        double transportExpense = databaseHelper.getCategoryExpense("Transportation");
        double shoppingExpense = databaseHelper.getCategoryExpense("Shopping");
        double billsExpense = databaseHelper.getCategoryExpense("Bills");

        String response = "";
        String qLower = question.toLowerCase();

        if (qLower.contains("where") || qLower.contains("spend") || qLower.contains("most")) {
            String highestCat = "Food";
            double maxVal = foodExpense;
            if (transportExpense > maxVal) { highestCat = "Transportation"; maxVal = transportExpense; }
            if (shoppingExpense > maxVal) { highestCat = "Shopping"; maxVal = shoppingExpense; }
            if (billsExpense > maxVal) { highestCat = "Bills"; maxVal = billsExpense; }

            response = "📊 Based on your recorded transactions, your highest spending category this month is " + highestCat + " with Rs. " + String.format("%,.0f", maxVal) + ". This accounts for " + String.format("%,.1f", (maxVal / (totalExpense > 0 ? totalExpense : 1)) * 100) + "% of your total expenses.";
        } else if (qLower.contains("reduce") || qLower.contains("save") || qLower.contains("expense")) {
            response = "💡 AI Recommendation: To reduce your expenses, consider cutting back on discretionary shopping and dining out. Your food expenses (Rs. " + String.format("%,.0f", foodExpense) + ") are quite high this week. Preparing meals at home could save you approx. Rs. 5,000 this month.";
        } else if (qLower.contains("exceed") || qLower.contains("budget")) {
            double remaining = budget - totalExpense;
            if (remaining >= 0) {
                response = "⚠️ Budget Status: You have spent Rs. " + String.format("%,.0f", totalExpense) + " out of your Rs. " + String.format("%,.0f", budget) + " budget. You currently have Rs. " + String.format("%,.0f", remaining) + " remaining. You are on track to stay within budget!";
            } else {
                response = "🚨 Warning: You have exceeded your monthly budget of Rs. " + String.format("%,.0f", budget) + " by Rs. " + String.format("%,.0f", Math.abs(remaining)) + ". Immediate spending control is advised.";
            }
        } else {
            response = "🤖 SmartSpend AI Analysis: Total Income: Rs. " + String.format("%,.0f", totalIncome) + " | Total Expenses: Rs. " + String.format("%,.0f", totalExpense) + ". Your savings progress is steady. Keep tracking daily to maintain financial health!";
        }

        binding.tvAiResponse.setText(response);
    }
}
