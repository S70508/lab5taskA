package com.example.themefontprefslab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout rootLayout;
    TextView txtTitle, txtPreview, txtFontLabel;
    Spinner spTheme;
    SeekBar seekFont;
    Button btnSave, btnReset; // Add btnReset

    PrefManager pm;
    String[] themes = {"light", "dark", "blue"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind views (add btnReset)
        rootLayout = findViewById(R.id.rootLayout);
        txtTitle = findViewById(R.id.txtTitle);
        txtPreview = findViewById(R.id.txtPreview);
        txtFontLabel = findViewById(R.id.txtFontLabel);
        spTheme = findViewById(R.id.spTheme);
        seekFont = findViewById(R.id.seekFont);
        btnSave = findViewById(R.id.btnSave);
        btnReset = findViewById(R.id.btnReset); // Initialize reset button

        // Pref manager
        pm = new PrefManager(this);

        // Spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                themes
        );
        spTheme.setAdapter(adapter);

        // 1) Load saved settings (or defaults: blue + 18)
        String savedTheme = pm.getTheme();
        int savedFontSize = safeFont(pm.getFontSize());

        // 2) Set UI controls to saved values
        spTheme.setSelection(themeIndex(savedTheme));
        seekFont.setProgress(savedFontSize);
        txtFontLabel.setText("Font Size: " + savedFontSize);

        // 3) Apply settings immediately on app start
        applyTheme(savedTheme);
        applyFontSize(savedFontSize);

        // 4) Save button applies + stores preferences
        btnSave.setOnClickListener(v -> {
            String selectedTheme = spTheme.getSelectedItem().toString();
            int selectedFont = safeFont(seekFont.getProgress());

            // Save to SharedPreferences
            pm.saveSettings(selectedTheme, selectedFont);

            // Apply to dashboard
            applyTheme(selectedTheme);
            applyFontSize(selectedFont);

            txtFontLabel.setText("Font Size: " + selectedFont);
        });

        // 5) Reset button functionality
        btnReset.setOnClickListener(v -> {
            // Set defaults: blue theme, font size 18
            String defaultTheme = "blue";
            int defaultFontSize = 18;

            // Update UI controls
            spTheme.setSelection(themeIndex(defaultTheme));
            seekFont.setProgress(defaultFontSize);
            txtFontLabel.setText("Font Size: " + defaultFontSize);

            // Save to SharedPreferences
            pm.saveSettings(defaultTheme, defaultFontSize);

            // Apply to UI immediately
            applyTheme(defaultTheme);
            applyFontSize(defaultFontSize);


        });


        seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtFontLabel.setText("Font Size: " + safeFont(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    // Helper methods
    private int safeFont(int value) {
        return (value < 12) ? 12 : value;
    }

    private int themeIndex(String theme) {
        for (int i = 0; i < themes.length; i++) {
            if (themes[i].equals(theme)) return i;
        }
        return 2; // default to "blue"
    }

    private void applyFontSize(int fontSize) {
        txtTitle.setTextSize(fontSize + 4);
        txtPreview.setTextSize(fontSize);
        txtFontLabel.setTextSize(Math.max(12, fontSize - 2));
    }

    private void applyTheme(String theme) {
        if (theme.equals("dark")) {
            rootLayout.setBackgroundColor(0xFF222222);
            txtTitle.setTextColor(0xFFFFFFFF);
            txtPreview.setTextColor(0xFFFFFFFF);
            txtFontLabel.setTextColor(0xFFFFFFFF);
        } else if (theme.equals("blue")) {
            rootLayout.setBackgroundColor(0xFF0D47A1);
            txtTitle.setTextColor(0xFFFFFFFF);
            txtPreview.setTextColor(0xFFFFFFFF);
            txtFontLabel.setTextColor(0xFFFFFFFF);
        } else { // light
            rootLayout.setBackgroundColor(0xFFFFFFFF);
            txtTitle.setTextColor(0xFF000000);
            txtPreview.setTextColor(0xFF000000);
            txtFontLabel.setTextColor(0xFF000000);
        }
    }
}