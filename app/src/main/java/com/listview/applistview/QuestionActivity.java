package com.listview.applistview;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class QuestionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        TextView txtQuestion = findViewById(R.id.txtQuestion);
        Button btnOui = findViewById(R.id.btnOui);
        Button btnNon = findViewById(R.id.btnNon);

        String titre = getIntent().getStringExtra("titre");
        String question = getIntent().getStringExtra("question");

        txtQuestion.setText(question);

        // Bouton OUI
        btnOui.setOnClickListener(v -> {
            showResult("Vous utilisez " + titre);
        });

        // Bouton NON
        btnNon.setOnClickListener(v -> {
            showResult("Vous n'utilisez pas " + titre);
        });
    }

    private void showResult(String message) {
        AlertDialog.Builder adb = new AlertDialog.Builder(QuestionActivity.this);
        adb.setTitle("Information");
        adb.setMessage(message);
        adb.setPositiveButton("OK", (dialog, which) -> finish());
        adb.show();
    }
}
