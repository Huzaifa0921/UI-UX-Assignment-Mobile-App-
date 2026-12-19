package com.example.uihuzaifa.data;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private static final String PREF_NAME = "SmartSpendPrefs";
    private static final String KEY_ONBOARDING = "onboarding_completed";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_MONTHLY_INCOME = "monthly_income";
    private static final String KEY_MONTHLY_BUDGET = "monthly_budget";
    private static final String KEY_SAVINGS_GOAL = "savings_goal";
    private static final String KEY_CURRENCY = "currency";
    private static final String KEY_DARK_MODE = "dark_mode";

    private final SharedPreferences preferences;

    public PreferenceManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isOnboardingCompleted() {
        return preferences.getBoolean(KEY_ONBOARDING, false);
    }

    public void setOnboardingCompleted(boolean completed) {
        preferences.edit().putBoolean(KEY_ONBOARDING, completed).apply();
    }

    public String getUserName() {
        return preferences.getString(KEY_USER_NAME, "Mohammad Huzaifa");
    }

    public void setUserName(String name) {
        preferences.edit().putString(KEY_USER_NAME, name).apply();
    }

    public double getMonthlyIncome() {
        return preferences.getFloat(KEY_MONTHLY_INCOME, 50000f);
    }

    public void setMonthlyIncome(double income) {
        preferences.edit().putFloat(KEY_MONTHLY_INCOME, (float) income).apply();
    }

    public double getMonthlyBudget() {
        return preferences.getFloat(KEY_MONTHLY_BUDGET, 30000f);
    }

    public void setMonthlyBudget(double budget) {
        preferences.edit().putFloat(KEY_MONTHLY_BUDGET, (float) budget).apply();
    }

    public double getSavingsGoal() {
        return preferences.getFloat(KEY_SAVINGS_GOAL, 10000f);
    }

    public void setSavingsGoal(double goal) {
        preferences.edit().putFloat(KEY_SAVINGS_GOAL, (float) goal).apply();
    }

    public String getCurrency() {
        return preferences.getString(KEY_CURRENCY, "PKR");
    }

    public void setCurrency(String currency) {
        preferences.edit().putString(KEY_CURRENCY, currency).apply();
    }

    public boolean isDarkMode() {
        return preferences.getBoolean(KEY_DARK_MODE, false);
    }

    public void setDarkMode(boolean darkMode) {
        preferences.edit().putBoolean(KEY_DARK_MODE, darkMode).apply();
    }
}
