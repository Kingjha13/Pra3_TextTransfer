package com.example.texttransfer;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivityJava extends AppCompatActivity {

    TextView tvMessage;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvMessage = findViewById(R.id.tvMessage);
        btnBack = findViewById(R.id.btnBack);

        String name = getIntent().getStringExtra("name");
        if (name == null) {
            name = "No Message";
        }

        tvMessage.setText("Received Message:\n" + name);

        btnBack.setOnClickListener(v -> finish());
    }
}
