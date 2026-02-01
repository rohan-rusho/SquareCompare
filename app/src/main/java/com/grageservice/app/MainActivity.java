package com.grageservice.app;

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

    private EditText editTextNumberA, editTextNumberB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSquareCompareResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumberA = findViewById(R.id.editTextNumberA);
        editTextNumberB = findViewById(R.id.editTextNumberB);
        btnCalculate = findViewById(R.id.btnCalculateSquareCompare);
        btnCopy = findViewById(R.id.btnCopySquareCompare);
        btnShare = findViewById(R.id.btnShareSquareCompare);
        btnReset = findViewById(R.id.btnResetSquareCompare);
        resultCard = findViewById(R.id.resultCardSquareCompare);
        textSquareCompareResult = findViewById(R.id.textSquareCompareResult);

        resultCard.setVisibility(View.VISIBLE);
        textSquareCompareResult.setText("Larger square will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                compareSquares();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void compareSquares() {
        String aStr = editTextNumberA.getText().toString().trim();
        String bStr = editTextNumberB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);

            double aSq = a * a;
            double bSq = b * b;

            if (aSq > bSq) {
                resultText = String.format("A² = %.2f is larger\nA: %.2f, B: %.2f", aSq, a, b);
            } else if (bSq > aSq) {
                resultText = String.format("B² = %.2f is larger\nA: %.2f, B: %.2f", bSq, a, b);
            } else {
                resultText = String.format("Both squares equal (%.2f)\nA: %.2f, B: %.2f", aSq, a, b);
            }
            textSquareCompareResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SquareCompare Result", resultText);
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
        editTextNumberA.setText("");
        editTextNumberB.setText("");
        resultText = "";
        textSquareCompareResult.setText("Larger square will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}