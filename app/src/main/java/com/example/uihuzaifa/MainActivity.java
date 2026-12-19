package com.example.uihuzaifa;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.uihuzaifa.databinding.ActivityMainBinding;
import com.example.uihuzaifa.dialog.AddTransactionBottomSheet;
import com.example.uihuzaifa.fragment.BudgetFragment;
import com.example.uihuzaifa.fragment.HomeFragment;
import com.example.uihuzaifa.fragment.InsightsFragment;
import com.example.uihuzaifa.fragment.ProfileFragment;
import com.example.uihuzaifa.fragment.TransactionsFragment;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment fragment = null;
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                fragment = new HomeFragment();
            } else if (id == R.id.nav_transactions) {
                fragment = new TransactionsFragment();
            } else if (id == R.id.nav_budget) {
                fragment = new BudgetFragment();
            } else if (id == R.id.nav_insights) {
                fragment = new InsightsFragment();
            } else if (id == R.id.nav_profile) {
                fragment = new ProfileFragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }
            return false;
        });

        binding.fabAdd.setOnClickListener(v -> {
            AddTransactionBottomSheet bottomSheet = new AddTransactionBottomSheet();
            bottomSheet.show(getSupportFragmentManager(), "AddTransactionBottomSheet");
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(binding.fragmentContainer.getId(), fragment)
                .commit();
    }

    public void navigateToTransactions() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_transactions);
    }
}
