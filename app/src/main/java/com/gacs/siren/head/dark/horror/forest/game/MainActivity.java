package com.gacs.siren.head.dark.horror.forest.game;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextWeight, editTextReps;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textGymVolumeResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextWeight = findViewById(R.id.editTextWeight);
        editTextReps = findViewById(R.id.editTextReps);
        btnCalculate = findViewById(R.id.btnCalculateGymVolume);
        btnCopy = findViewById(R.id.btnCopyGymVolume);
        btnShare = findViewById(R.id.btnShareGymVolume);
        btnReset = findViewById(R.id.btnResetGymVolume);
        resultCard = findViewById(R.id.resultCardGymVolume);
        textGymVolumeResult = findViewById(R.id.textGymVolumeResult);

        resultCard.setVisibility(View.VISIBLE);
        textGymVolumeResult.setText("Volume lifted will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateGymVolume();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateGymVolume() {
        String weightStr = editTextWeight.getText().toString().trim();
        String repsStr = editTextReps.getText().toString().trim();

        if (weightStr.isEmpty() || repsStr.isEmpty()) {
            Toast.makeText(this, "Enter weight and reps.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            int reps = Integer.parseInt(repsStr);

            if (weight <= 0 || reps <= 0) {
                resultText = "Weight and reps must be positive.";
            } else {
                double volume = weight * reps;
                resultText = "Volume Lifted: " + String.format("%.2f", volume) + " kg";
            }
            textGymVolumeResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textGymVolumeResult.setText("Volume lifted will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("GymVolume Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextWeight.setText("");
        editTextReps.setText("");
        resultText = "";
        textGymVolumeResult.setText("Volume lifted will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}