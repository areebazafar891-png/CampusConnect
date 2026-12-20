package com.example.campusconnect;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DepartmentDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setText("Department Details");
        textView.setTextSize(24);
        textView.setPadding(30, 30, 30, 30);

        setContentView(textView);
    }
}
