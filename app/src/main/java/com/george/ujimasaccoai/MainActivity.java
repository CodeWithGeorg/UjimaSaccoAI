package com.george.ujimasaccoai;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnApplyLoan = findViewById(R.id.btnApplyLoan);
        Button btnFinancialLiteracy = findViewById(R.id.btnFinancialLiteracy);
        Button btnHumanReview = findViewById(R.id.btnHumanReview);

        btnApplyLoan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LoanApplicationActivity.class));
            }
        });

        btnFinancialLiteracy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ScoutActivity.class));
            }
        });

        btnHumanReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, HunterActivity.class));
            }
        });
    }
}