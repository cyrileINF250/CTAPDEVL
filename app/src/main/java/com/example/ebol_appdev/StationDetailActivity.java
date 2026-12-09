package com.example.ebol_appdev;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ebol_appdev.databinding.ActivityStationDetailBinding;

public class StationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_STATION_ID = "extra_station_id";
    public static final String EXTRA_STATION_CODE = "extra_station_code";
    public static final String EXTRA_LAB_ROOM = "extra_lab_room";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String EXTRA_ISSUE_NOTE = "extra_issue_note";

    private static final String LEGACY_EXTRA_STATUS = "status";
    private static final String LEGACY_EXTRA_ISSUE_NOTE = "issue_note";

    private ActivityStationDetailBinding binding;
    private String stationId = "";
    private String stationCode = "PC-01";
    private String labRoom = "CompLab 1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityStationDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String[] statuses = {"Ready", "Needs Check", "Issue Logged"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, statuses);
        binding.spStatus.setAdapter(adapter);

        Intent incoming = getIntent();
        String currentStatus = "Ready";
        String currentNote = "";

        if (incoming != null) {
            if (incoming.hasExtra(EXTRA_STATION_ID)) {
                String idVal = incoming.getStringExtra(EXTRA_STATION_ID);
                if (idVal != null) {
                    stationId = idVal;
                }
            }

            if (incoming.hasExtra(EXTRA_STATION_CODE)) {
                String codeVal = incoming.getStringExtra(EXTRA_STATION_CODE);
                if (codeVal != null && !codeVal.trim().isEmpty()) {
                    stationCode = codeVal;
                }
            } else if (incoming.hasExtra(MainActivity.EXTRA_STATION_CODE)) {
                String mainCodeVal = incoming.getStringExtra(MainActivity.EXTRA_STATION_CODE);
                if (mainCodeVal != null && !mainCodeVal.trim().isEmpty()) {
                    stationCode = mainCodeVal;
                }
            }

            if (incoming.hasExtra(EXTRA_LAB_ROOM)) {
                String roomVal = incoming.getStringExtra(EXTRA_LAB_ROOM);
                if (roomVal != null && !roomVal.trim().isEmpty()) {
                    labRoom = roomVal;
                }
            }

            if (incoming.hasExtra(EXTRA_STATUS)) {
                String statusVal = incoming.getStringExtra(EXTRA_STATUS);
                if (statusVal != null) {
                    currentStatus = statusVal;
                }
            } else if (incoming.hasExtra(MainActivity.EXTRA_STATUS)) {
                String mainStatusVal = incoming.getStringExtra(MainActivity.EXTRA_STATUS);
                if (mainStatusVal != null) {
                    currentStatus = mainStatusVal;
                }
            } else if (incoming.hasExtra(LEGACY_EXTRA_STATUS)) {
                String legacyStatus = incoming.getStringExtra(LEGACY_EXTRA_STATUS);
                if (legacyStatus != null) {
                    currentStatus = legacyStatus;
                }
            }

            if (incoming.hasExtra(EXTRA_ISSUE_NOTE)) {
                String noteVal = incoming.getStringExtra(EXTRA_ISSUE_NOTE);
                if (noteVal != null) {
                    currentNote = noteVal;
                }
            } else if (incoming.hasExtra(MainActivity.EXTRA_ISSUE_NOTE)) {
                String mainNoteVal = incoming.getStringExtra(MainActivity.EXTRA_ISSUE_NOTE);
                if (mainNoteVal != null) {
                    currentNote = mainNoteVal;
                }
            } else if (incoming.hasExtra(LEGACY_EXTRA_ISSUE_NOTE)) {
                String legacyNote = incoming.getStringExtra(LEGACY_EXTRA_ISSUE_NOTE);
                if (legacyNote != null) {
                    currentNote = legacyNote;
                }
            }
        }

        binding.tvDetailTitle.setText(getString(R.string.inspect_station_room_title, stationCode, labRoom));
        binding.etIssueNote.setText(currentNote);

        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equalsIgnoreCase(currentStatus)) {
                binding.spStatus.setSelection(i);
                break;
            }
        }

        binding.btnSaveInspection.setOnClickListener(v -> {
            String updatedStatus = binding.spStatus.getSelectedItem().toString();
            String updatedNote = binding.etIssueNote.getText().toString().trim();

            if ("Issue Logged".equals(updatedStatus) && updatedNote.isEmpty()) {
                Toast.makeText(this, "Enter an issue note before saving.", Toast.LENGTH_SHORT).show();
                return;
            }

            String finalNote = updatedNote.isEmpty() ? "No issues reported" : updatedNote;
            setResult(RESULT_OK, buildResultIntent(updatedStatus, finalNote));
            finish();
        });
    }

    private Intent buildResultIntent(String updatedStatus, String finalNote) {
        Intent resultIntent = new Intent();
        resultIntent.putExtra(EXTRA_STATION_ID, stationId);
        resultIntent.putExtra(EXTRA_STATION_CODE, stationCode);
        resultIntent.putExtra(EXTRA_LAB_ROOM, labRoom);
        resultIntent.putExtra(EXTRA_STATUS, updatedStatus);
        resultIntent.putExtra(EXTRA_ISSUE_NOTE, finalNote);
        resultIntent.putExtra(MainActivity.EXTRA_STATUS, updatedStatus);
        resultIntent.putExtra(MainActivity.EXTRA_ISSUE_NOTE, finalNote);
        resultIntent.putExtra(LEGACY_EXTRA_STATUS, updatedStatus);
        resultIntent.putExtra(LEGACY_EXTRA_ISSUE_NOTE, finalNote);
        return resultIntent;
    }
}