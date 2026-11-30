package com.example.ebol_appdev;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


public class StationDetailActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_station_detail);


        TextView tvDetailTitle = findViewById(R.id.tvDetailTitle);
        Spinner spStatus = findViewById(R.id.spStatus);
        EditText etIssueNote = findViewById(R.id.etIssueNote);
        Button btnSaveInspection = findViewById(R.id.btnSaveInspection);


        String[] statuses = {"Ready", "Needs Check", "Issue Logged"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, statuses);
        spStatus.setAdapter(adapter);


        String code = getIntent().getStringExtra(MainActivity.EXTRA_STATION_CODE);
        String status = getIntent().getStringExtra(MainActivity.EXTRA_STATUS);
        String note = getIntent().getStringExtra(MainActivity.EXTRA_ISSUE_NOTE);


        tvDetailTitle.setText(getString(R.string.inspect_station_title, code != null ? code : "PC-01"));
        if (note != null) {
            etIssueNote.setText(note);
        }
        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equals(status)) {
                spStatus.setSelection(i);
                break;
            }
        }


        btnSaveInspection.setOnClickListener(v -> {
            String updatedNote = etIssueNote.getText().toString().trim();
            String selectedStatus = spStatus.getSelectedItem().toString();
            if ("Issue Logged".equals(selectedStatus) && updatedNote.isEmpty()) {
                Toast.makeText(this, "Enter an issue note before saving.", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent reply = new Intent();
            reply.putExtra(MainActivity.EXTRA_STATUS, selectedStatus);
            reply.putExtra(MainActivity.EXTRA_ISSUE_NOTE, updatedNote.isEmpty() ? "No issues reported" : updatedNote);
            setResult(RESULT_OK, reply);
            finish();
        });
    }
}

