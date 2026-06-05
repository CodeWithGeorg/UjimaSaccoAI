package com.george.ujimasaccoai;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class LoanApplicationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_application);

        final EditText etName = findViewById(R.id.etName);
        final EditText etOccupation = findViewById(R.id.etOccupation);
        final EditText etCounty = findViewById(R.id.etCounty);
        final EditText etLoanAmount = findViewById(R.id.etLoanAmount);
        final EditText etChildren = findViewById(R.id.etChildren);
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // In a real app, we might pass data to the next activity
                Intent intent = new Intent(LoanApplicationActivity.this, GuardianActivity.class);
                startActivity(intent);
            }
        });
    }
}