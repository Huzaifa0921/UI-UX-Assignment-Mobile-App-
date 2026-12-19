package com.example.uihuzaifa.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.uihuzaifa.R;
import com.example.uihuzaifa.data.DatabaseHelper;
import com.example.uihuzaifa.databinding.DialogAddTransactionBinding;
import com.example.uihuzaifa.model.Transaction;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddTransactionBottomSheet extends BottomSheetDialogFragment {
    private DialogAddTransactionBinding binding;
    private DatabaseHelper databaseHelper;
    private OnTransactionSavedListener listener;

    public interface OnTransactionSavedListener {
        void onTransactionSaved();
    }

    public void setListener(OnTransactionSavedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DialogAddTransactionBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());

        String[] categories = {"Food", "Transportation", "Shopping", "Education", "Entertainment", "Bills", "Healthcare", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories);
        binding.spinnerCategory.setAdapter(adapter);

        String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        binding.etDate.setText(currentDate);

        binding.btnSave.setOnClickListener(v -> {
            String title = binding.etTitle.getText().toString().trim();
            String amountStr = binding.etAmount.getText().toString().trim();
            String category = binding.spinnerCategory.getSelectedItem().toString();
            String date = binding.etDate.getText().toString().trim();
            String type = binding.rbIncome.isChecked() ? "INCOME" : "EXPENSE";

            if (title.isEmpty()) {
                binding.etTitle.setError("Enter title");
                return;
            }
            if (amountStr.isEmpty()) {
                binding.etAmount.setError("Enter amount");
                return;
            }

            double amount = Double.parseDouble(amountStr);
            Transaction transaction = new Transaction(title, amount, category, type, date, "");
            databaseHelper.addTransaction(transaction);

            Toast.makeText(requireContext(), "Transaction saved successfully!", Toast.LENGTH_SHORT).show();
            if (listener != null) {
                listener.onTransactionSaved();
            }
            dismiss();
        });
    }
}
