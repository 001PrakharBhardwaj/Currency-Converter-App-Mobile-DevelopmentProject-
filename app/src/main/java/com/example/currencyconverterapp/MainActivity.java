package com.example.currencyconverterapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    Spinner fromCurrency, toCurrency;
    EditText amount;
    TextView result;
    Button convertBtn, settingsBtn;

    String[] currencies = {"INR", "USD", "EUR", "JPY"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        loadTheme(); // Apply saved theme
        setContentView(R.layout.activity_main);

        // Linking UI with java variable
        fromCurrency = findViewById(R.id.fromCurrency);
        toCurrency = findViewById(R.id.toCurrency);
        amount = findViewById(R.id.amount);
        result = findViewById(R.id.result);
        convertBtn = findViewById(R.id.convertBtn);
        settingsBtn = findViewById(R.id.settingsBtn);

        // Spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, currencies);

        fromCurrency.setAdapter(adapter);
        toCurrency.setAdapter(adapter);

        // Convert button
        convertBtn.setOnClickListener(v -> {
            if (amount.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
                return;
            }

            String from = fromCurrency.getSelectedItem().toString();
            String to = toCurrency.getSelectedItem().toString();

            double amt = Double.parseDouble(amount.getText().toString());
            double res = convert(from, to, amt);

            result.setText(String.format("%.2f %s", res, to));
        });

        // Open Settings
        settingsBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SettingsActivity.class));
        });
    }

    // Conversion logic
    double convert(String from, String to, double amount) {
        double inr = 0;

        switch (from) {
            case "INR": inr = amount; break;
            case "USD": inr = amount * 83; break;
            case "EUR": inr = amount * 90; break;
            case "JPY": inr = amount * 0.55; break;
        }

        switch (to) {
            case "INR": return inr;
            case "USD": return inr / 83;
            case "EUR": return inr / 90;
            case "JPY": return inr / 0.55;
        }

        return 0;
    }

    // Theme loader
    void loadTheme() {
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        boolean darkMode = prefs.getBoolean("darkMode", false);

        if (darkMode)
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        else
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    }
}