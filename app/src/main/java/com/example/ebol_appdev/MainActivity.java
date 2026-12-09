package com.example.ebol_appdev;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.ebol_appdev.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_STATION_CODE = "com.example.ebol_appdev.EXTRA_STATION_CODE";
    public static final String EXTRA_STATUS = "com.example.ebol_appdev.EXTRA_STATUS";
    public static final String EXTRA_ISSUE_NOTE = "com.example.ebol_appdev.EXTRA_ISSUE_NOTE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fcvStationContainer, new StationListFragment())
                    .commit();
        }
    }
}