package com.example.ebol_appdev;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;


import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {


    public static final String EXTRA_STATION_CODE = "com.example.ebol_appdev.EXTRA_STATION_CODE";
    public static final String EXTRA_STATUS = "com.example.ebol_appdev.EXTRA_STATUS";
    public static final String EXTRA_ISSUE_NOTE = "com.example.ebol_appdev.EXTRA_ISSUE_NOTE";


    private static final String MAINTENANCE_PHONE = "tel:0288881234";


    private TextView tvStationCode;
    private TextView tvStationStatus;
    private TextView tvStationSpec;


    private final String[] stationCodes = {"PC-07", "PC-08", "PC-09"};
    private final String[] stationSpecs = {
            "16GB RAM • Emulator KVM • USB Port Checked",
            "32GB RAM • Android Studio SDK • Dual Monitor",
            "16GB RAM • ADB Wireless • Ethernet Verified"
    };
    private final String[] stationStatuses = {"Needs Check", "Ready", "Needs Check"};
    private final String[] stationNotes = {null, "No issues reported", null};


    private int currentIndex = 0;


    private final ActivityResultLauncher<Intent> inspectStationLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String updatedStatus = result.getData().getStringExtra(EXTRA_STATUS);
                    String updatedNote = result.getData().getStringExtra(EXTRA_ISSUE_NOTE);


                    if (updatedStatus != null) {
                        stationStatuses[currentIndex] = updatedStatus;
                    }
                    if (updatedNote != null) {
                        stationNotes[currentIndex] = updatedNote;
                    }
                    renderStation();
                }
            });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        tvStationCode = findViewById(R.id.tvStationCode);
        tvStationStatus = findViewById(R.id.tvStationStatus);
        tvStationSpec = findViewById(R.id.tvStationSpec);


        Button btnSwitchStation = findViewById(R.id.btnSwitchStation);
        Button btnInspectStation = findViewById(R.id.btnInspectStation);
        Button btnShareReport = findViewById(R.id.btnShareReport);
        Button btnSupportCall = findViewById(R.id.btnSupportCall);


        renderStation();


        btnSwitchStation.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % stationCodes.length;
            renderStation();
        });


        btnInspectStation.setOnClickListener(v -> {
            Intent intent = new Intent(this, StationDetailActivity.class);
            intent.putExtra(EXTRA_STATION_CODE, stationCodes[currentIndex]);
            intent.putExtra(EXTRA_STATUS, stationStatuses[currentIndex]);
            intent.putExtra(EXTRA_ISSUE_NOTE, stationNotes[currentIndex]);
            inspectStationLauncher.launch(intent);
        });


        btnShareReport.setOnClickListener(v -> {
            String noteText = stationNotes[currentIndex] != null ? stationNotes[currentIndex] : "No issues reported";
            String summary = "Station: " + stationCodes[currentIndex]
                    + "\nStatus: " + stationStatuses[currentIndex]
                    + "\nNote: " + noteText;


            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, summary);
            startActivity(Intent.createChooser(shareIntent, "Share Station Status"));
        });


        btnSupportCall.setOnClickListener(v -> {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse(MAINTENANCE_PHONE));
            startActivity(dialIntent);
        });
    }


    private void renderStation() {
        tvStationCode.setText(getString(R.string.station_code_sdk, stationCodes[currentIndex]));
        tvStationStatus.setText(stationStatuses[currentIndex]);
        tvStationSpec.setText(stationSpecs[currentIndex]);
    }
}

