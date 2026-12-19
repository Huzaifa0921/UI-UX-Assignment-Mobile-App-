package com.example.uihuzaifa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.uihuzaifa.R;
import com.example.uihuzaifa.model.Transaction;

import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    private List<Transaction> transactionList;
    private final OnTransactionClickListener listener;

    public interface OnTransactionClickListener {
        void onTransactionClick(Transaction transaction);
    }

    public TransactionAdapter(List<Transaction> transactionList, OnTransactionClickListener listener) {
        this.transactionList = transactionList;
        this.listener = listener;
    }

    public void updateList(List<Transaction> newList) {
        this.transactionList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction t = transactionList.get(position);
        holder.tvTitle.setText(t.getTitle());
        holder.tvCategory.setText(t.getCategory());
        holder.tvDate.setText(t.getDate());

        boolean isIncome = "INCOME".equalsIgnoreCase(t.getType());
        String sign = isIncome ? "+Rs. " : "-Rs. ";
        String formattedAmount = String.format(Locale.getDefault(), "%,.0f", t.getAmount());
        holder.tvAmount.setText(sign + formattedAmount);
        holder.tvAmount.setTextColor(holder.itemView.getContext().getResources().getColor(
                isIncome ? R.color.income_green : R.color.expense_red, null
        ));

        int iconRes = android.R.drawable.ic_menu_agenda;
        String cat = t.getCategory();
        if (cat != null) {
            switch (cat.toLowerCase()) {
                case "food": iconRes = android.R.drawable.ic_menu_myplaces; break;
                case "transportation": iconRes = android.R.drawable.ic_menu_directions; break;
                case "shopping": iconRes = android.R.drawable.ic_menu_manage; break;
                case "education": iconRes = android.R.drawable.ic_menu_compass; break;
                case "entertainment": iconRes = android.R.drawable.ic_menu_gallery; break;
                case "bills": iconRes = android.R.drawable.ic_menu_info_details; break;
                case "healthcare": iconRes = android.R.drawable.ic_menu_call; break;
                default: iconRes = android.R.drawable.ic_menu_agenda; break;
            }
        }
        holder.imgCategory.setImageResource(iconRes);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onTransactionClick(t);
        });
    }

    @Override
    public int getItemCount() {
        return transactionList != null ? transactionList.size() : 0;
    }

    static class TransactionViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCategory, tvDate, tvAmount;
        ImageView imgCategory;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            imgCategory = itemView.findViewById(R.id.imgCategory);
        }
    }
}
