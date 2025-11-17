package com.listview.applistview;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String titre = getIntent().getStringExtra("titre");
        String question = getIntent().getStringExtra("question");

        AlertDialog.Builder adb = new AlertDialog.Builder(ResultActivity.this);
        adb.setTitle("Question sur " + titre);
        adb.setMessage(question);

        adb.setPositiveButton("Oui", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                showResult("Vous utilisez " + titre);
            }
        });

        adb.setNegativeButton("Non", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                showResult("Vous n'utilisez pas " + titre);
            }
        });

        adb.setCancelable(false);
        adb.show();
    }

    private void showResult(String msg) {
        AlertDialog.Builder adb = new AlertDialog.Builder(ResultActivity.this);
        adb.setTitle("Information");
        adb.setMessage(msg);
        adb.setPositiveButton("Ok", (dialog, which) -> finish());
        adb.show();
        }
}
