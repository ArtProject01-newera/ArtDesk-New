package com.alfadesk.artdroid;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import com.alfadesk.artdroid.utils.ConfigManager;
import com.alfadesk.artdroid.utils.IconCache;
import com.alfadesk.artdroid.utils.SystemTrayHelper;
import com.alfadesk.artdroid.utils.ThemeHelper;

public class SettingsActivity extends AppCompatActivity {

    private ConfigManager config;

    private final ActivityResultLauncher<String> wallpaperPickerLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    try {
                        getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } catch (Exception ignored) {
                    }
                    config.setWallpaperUri(uri.toString());
                    Toast.makeText(this, "Custom wallpaper applied", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        config = new ConfigManager(this);
        ThemeHelper.applyNightMode(config);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        findViewById(R.id.btnSettingsBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSetDefaultLauncher).setOnClickListener(v ->
                SystemTrayHelper.openAndroidSettings(this, Settings.ACTION_HOME_SETTINGS));

        RadioGroup rgTheme = findViewById(R.id.rgThemeMode);
        int mode = config.getThemeMode();
        if (mode == 1) rgTheme.check(R.id.rbThemeLight);
        else if (mode == 2) rgTheme.check(R.id.rbThemeDark);
        else rgTheme.check(R.id.rbThemeSystem);

        rgTheme.setOnCheckedChangeListener((group, checkedId) -> {
            int next = 0;
            if (checkedId == R.id.rbThemeLight) next = 1;
            else if (checkedId == R.id.rbThemeDark) next = 2;
            config.setThemeMode(next);
            ThemeHelper.applyNightMode(config);
            recreate();
        });

        findViewById(R.id.btnWallBloom).setOnClickListener(v -> selectPresetWallpaper("bloom"));
        findViewById(R.id.btnWallMidnight).setOnClickListener(v -> selectPresetWallpaper("midnight"));
        findViewById(R.id.btnWallSunrise).setOnClickListener(v -> selectPresetWallpaper("sunrise"));
        findViewById(R.id.btnWallEmerald).setOnClickListener(v -> selectPresetWallpaper("emerald"));
        findViewById(R.id.btnPickCustomWallpaper).setOnClickListener(v -> wallpaperPickerLauncher.launch("image/*"));

        RadioGroup rgIcon = findViewById(R.id.rgIconSize);
        int iconMode = config.getIconSizeMode();
        if (iconMode == 0) rgIcon.check(R.id.rbIconSmall);
        else if (iconMode == 2) rgIcon.check(R.id.rbIconLarge);
        else rgIcon.check(R.id.rbIconMedium);

        rgIcon.setOnCheckedChangeListener((group, checkedId) -> {
            int next = 1;
            if (checkedId == R.id.rbIconSmall) next = 0;
            else if (checkedId == R.id.rbIconLarge) next = 2;
            config.setIconSizeMode(next);
            Toast.makeText(this, "Desktop icon size updated", Toast.LENGTH_SHORT).show();
        });

        SwitchCompat swCenter = findViewById(R.id.swTaskbarCenter);
        SwitchCompat swReduceAnim = findViewById(R.id.swReduceAnimations);
        SwitchCompat swLowRam = findViewById(R.id.swLowRamMode);

        swCenter.setChecked(config.isTaskbarCentered());
        swReduceAnim.setChecked(config.isReduceAnimations());
        swLowRam.setChecked(config.isLowRamMode(this));

        swCenter.setOnCheckedChangeListener((b, isChecked) -> config.setTaskbarCentered(isChecked));
        swReduceAnim.setOnCheckedChangeListener((b, isChecked) -> config.setReduceAnimations(isChecked));
        swLowRam.setOnCheckedChangeListener((b, isChecked) -> {
            config.setLowRamMode(isChecked);
            if (isChecked) IconCache.getInstance(this).clear();
        });

        EditText etProfile = findViewById(R.id.etProfileName);
        etProfile.setText(config.getUserName());
        findViewById(R.id.btnSaveProfileName).setOnClickListener(v -> {
            String n = etProfile.getText().toString().trim();
            if (!n.isEmpty()) {
                config.setUserName(n);
                Toast.makeText(this, "Profile name saved", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnBackupConfig).setOnClickListener(v -> {
            boolean ok = config.backupDesktopLayout();
            Toast.makeText(this, ok ? "Desktop layout backed up" : "Nothing to back up", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnRestoreConfig).setOnClickListener(v -> {
            boolean ok = config.restoreDesktopLayout();
            Toast.makeText(this, ok ? "Desktop layout restored" : "No backup found", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnClearCache).setOnClickListener(v -> {
            IconCache.getInstance(this).clear();
            Toast.makeText(this, "Icon & cache cleared", Toast.LENGTH_SHORT).show();
        });
    }

    private void selectPresetWallpaper(String key) {
        config.setWallpaperUri("");
        config.setWallpaperKey(key);
        Toast.makeText(this, "Wallpaper set to " + key, Toast.LENGTH_SHORT).show();
    }
}
