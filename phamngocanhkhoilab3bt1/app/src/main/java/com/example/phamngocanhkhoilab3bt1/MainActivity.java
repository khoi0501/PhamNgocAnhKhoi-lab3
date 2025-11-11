package com.example.phamngocanhkhoilab3bt1;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_ALLOW_LANDSCAPE = "key_allow_landscape";

    private SwitchMaterial orientationSwitch;
    private TextView orientationState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        orientationSwitch = findViewById(R.id.switch_orientation);
        orientationState = findViewById(R.id.tv_orientation_state);

        boolean allowLandscape = savedInstanceState == null
                || savedInstanceState.getBoolean(KEY_ALLOW_LANDSCAPE, true);
        orientationSwitch.setChecked(allowLandscape);
        applyOrientation(allowLandscape);

        orientationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> applyOrientation(isChecked));
    }

    private void applyOrientation(boolean allowLandscape) {
        if (allowLandscape) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
            orientationState.setText(getString(R.string.orientation_state_on));
        } else {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
            orientationState.setText(getString(R.string.orientation_state_off));
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_ALLOW_LANDSCAPE, orientationSwitch.isChecked());
    }
}