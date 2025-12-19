package com.example.themefontprefslab;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {

    private static final String PREF_NAME = "UserSettings";
    private static final String KEY_THEME = "theme";
    private static final String KEY_FONT_SIZE = "fontSize";

    private final SharedPreferences prefs;

    public PrefManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public String getTheme() {
        return prefs.getString(KEY_THEME, "blue");
    }

    public int getFontSize() {
        return prefs.getInt(KEY_FONT_SIZE, 18);
    }

    public void saveSettings(String theme, int fontSize) {
        prefs.edit()
                .putString(KEY_THEME, theme)
                .putInt(KEY_FONT_SIZE, fontSize)
                .apply();
    }
}