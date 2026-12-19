package com.example.uihuzaifa.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.uihuzaifa.data.DatabaseHelper;
import com.example.uihuzaifa.data.PreferenceManager;
import com.example.uihuzaifa.databinding.FragmentBudgetBinding;

import java.util.Locale;

public class BudgetFragment extends Fragment {
    private FragmentBudgetBinding binding;
    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBudgetBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        loadBudgetData();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadBudgetData();
    }

    private void loadBudgetData() {
        double budget = preferenceManager.getMonthlyBudget();
        double spent = databaseHelper.getTotalExpense();
        double remaining = budget - spent;
        int progress = budget > 0 ? (int) Math.min(100, (spent / budget) * 100) : 0;

        binding.tvBudgetLimit.setText("Rs. " + String.format(Locale.getDefault(), "%,.0f", budget));
        binding.progressBudget.setProgress(progress);
        binding.tvSpentAmount.setText("Spent: Rs. " + String.format(Locale.getDefault(), "%,.0f", spent));
        binding.tvRemainingBudget.setText("Remaining: Rs. " + String.format(Locale.getDefault(), "%,.0f", remaining));
    }
}
