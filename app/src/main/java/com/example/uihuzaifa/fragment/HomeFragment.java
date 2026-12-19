package com.example.uihuzaifa.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.uihuzaifa.MainActivity;
import com.example.uihuzaifa.adapter.TransactionAdapter;
import com.example.uihuzaifa.data.DatabaseHelper;
import com.example.uihuzaifa.data.PreferenceManager;
import com.example.uihuzaifa.databinding.FragmentHomeBinding;
import com.example.uihuzaifa.model.Transaction;

import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;
    private TransactionAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        binding.tvGreeting.setText("Hello, " + preferenceManager.getUserName() + " 👋");

        binding.tvViewAll.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTransactions();
            }
        });

        loadFinancialData();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadFinancialData();
    }

    private void loadFinancialData() {
        double income = databaseHelper.getTotalIncome();
        double expense = databaseHelper.getTotalExpense();
        double balance = income - expense;

        binding.tvBalance.setText("Rs. " + String.format(Locale.getDefault(), "%,.0f", balance));
        binding.tvIncome.setText("Rs. " + String.format(Locale.getDefault(), "%,.0f", income));
        binding.tvExpense.setText("Rs. " + String.format(Locale.getDefault(), "%,.0f", expense));

        List<Transaction> allTransactions = databaseHelper.getAllTransactions();
        int limit = Math.min(allTransactions.size(), 4);
        List<Transaction> recentList = allTransactions.subList(0, limit);

        adapter = new TransactionAdapter(recentList, transaction -> {
            // Click transaction preview
        });
        binding.rvRecentTransactions.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvRecentTransactions.setAdapter(adapter);
    }
}
