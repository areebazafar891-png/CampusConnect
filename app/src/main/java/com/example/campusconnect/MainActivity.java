package com.example.campusconnect;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView welcomeText = new TextView(this);
        welcomeText.setText("Welcome to CampusConnect");
        welcomeText.setTextSize(24);
        welcomeText.setPadding(30, 100, 30, 30);

        setContentView(welcomeText);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("CampusConnect");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Home");
        menu.add("About");
        menu.add("Departments");
        return true;
    }
}
