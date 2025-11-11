package com.example.phamngocanhkhoilab3bai2;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.content.SharedPreferences;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS = "locale_prefs";
    private static final String KEY_LOCALE_TAG = "locale_tag";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySavedLocale();
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Bottom quick language bar
        findViewById(R.id.langVi).setOnClickListener(v -> setLocaleAndPersist("vi"));
        findViewById(R.id.langEn).setOnClickListener(v -> setLocaleAndPersist("en"));
        findViewById(R.id.langFr).setOnClickListener(v -> setLocaleAndPersist("fr"));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.lang_vi) {
            setLocaleAndPersist("vi");
            return true;
        } else if (id == R.id.lang_en) {
            setLocaleAndPersist("en");
            return true;
        } else if (id == R.id.lang_fr) {
            setLocaleAndPersist("fr");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void setLocaleAndPersist(String languageTag) {
        LocaleListCompat appLocale = LocaleListCompat.forLanguageTags(languageTag);
        AppCompatDelegate.setApplicationLocales(appLocale);
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString(KEY_LOCALE_TAG, languageTag).apply();
    }

    private void applySavedLocale() {
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String tag = prefs.getString(KEY_LOCALE_TAG, null);
        if (tag != null && tag.length() > 0) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(tag));
        }
    }
}