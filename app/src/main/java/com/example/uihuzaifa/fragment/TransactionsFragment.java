package com.example.uihuzaifa.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.uihuzaifa.adapter.TransactionAdapter;
import com.example.uihuzaifa.data.DatabaseHelper;
import com.example.uihuzaifa.databinding.FragmentTransactionsBinding;
import com.example.uihuzaifa.model.Transaction;

import java.util.ArrayList;
import java.util.List;

public class TransactionsFragment extends Fragment {
    private FragmentTransactionsBinding binding;
    private DatabaseHelper databaseHelper;
    private TransactionAdapter adapter;
    private List<Transaction> transactionList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentTransactionsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());

        loadTransactions();

        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterTransactions(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        loadTransactions();
    }

    public void loadTransactions() {
        transactionList = databaseHelper.getAllTransactions();
        adapter = new TransactionAdapter(transactionList, transaction -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("Delete Transaction")
                    .setMessage("Are you sure you want to delete \"" + transaction.getTitle() + "\"?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        databaseHelper.deleteTransaction(transaction.getId());
                        loadTransactions();
                        Toast.makeText(requireContext(), "Transaction deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        binding.rvTransactions.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvTransactions.setAdapter(adapter);
    }

    private void filterTransactions(String query) {
        List<Transaction> filtered = new ArrayList<>();
        for (Transaction t : transactionList) {
            if (t.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                    t.getCategory().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(t);
            }
        }
        adapter.updateList(filtered);
    }
}
