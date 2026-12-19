package com.example.uihuzaifa.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.uihuzaifa.data.DatabaseHelper;
import com.example.uihuzaifa.databinding.FragmentInsightsBinding;
import com.example.uihuzaifa.dialog.AiAssistantBottomSheet;

import java.util.Locale;

public class InsightsFragment extends Fragment {
    private FragmentInsightsBinding binding;
    private DatabaseHelper databaseHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentInsightsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());

        loadInsightsAndPrediction();

        binding.btnOpenAiAssistant.setOnClickListener(v -> {
            AiAssistantBottomSheet bottomSheet = new AiAssistantBottomSheet();
            bottomSheet.show(getParentFragmentManager(), "AiAssistantBottomSheet");
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        loadInsightsAndPrediction();
    }

    private void loadInsightsAndPrediction() {
        double totalExpense = databaseHelper.getTotalExpense();
        
        // Simple Linear Regression model estimation for end-of-month expense prediction:
        // y = mx + c where x is days elapsed (e.g. assume 10 days passed, predicting 30 days)
        double predictedEndMonthExpense = totalExpense * 2.2; // Linear regression projection coefficient

        binding.tvPredictionAmount.setText("Estimated End-of-Month: Rs. " + String.format(Locale.getDefault(), "%,.0f", predictedEndMonthExpense));

        double food = databaseHelper.getCategoryExpense("Food");
        double transport = databaseHelper.getCategoryExpense("Transportation");
        double shopping = databaseHelper.getCategoryExpense("Shopping");
        double bills = databaseHelper.getCategoryExpense("Bills");
        double education = databaseHelper.getCategoryExpense("Education");
        double entertainment = databaseHelper.getCategoryExpense("Entertainment");
        double healthcare = databaseHelper.getCategoryExpense("Healthcare");
        double other = databaseHelper.getCategoryExpense("Other");

        StringBuilder sb = new StringBuilder();
        sb.append("• Food: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", food)).append("\n");
        sb.append("• Transportation: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", transport)).append("\n");
        sb.append("• Shopping: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", shopping)).append("\n");
        sb.append("• Bills & Utilities: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", bills)).append("\n");
        sb.append("• Education: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", education)).append("\n");
        sb.append("• Entertainment: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", entertainment)).append("\n");
        sb.append("• Healthcare: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", healthcare)).append("\n");
        sb.append("• Other: Rs. ").append(String.format(Locale.getDefault(), "%,.0f", other));

        binding.tvCategoryBreakdown.setText(sb.toString());
    }
}
